package com.example.demo.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import com.example.demo.entity.UserRegister;
import com.example.demo.model.ResponseMessage;
import com.example.demo.model.UserDataResponse;
import com.example.demo.model.UserRequestDto;
import com.example.demo.service.UserRegisterService;
import com.example.demo.utility.Constants;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(UserRegisterController.class)
@AutoConfigureMockMvc(addFilters = false)
class UserRegisterControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserRegisterService userRegisterService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateUserRegister() throws Exception {
        UserRequestDto userRequest = new UserRequestDto();
        userRequest.setEmail("test@gmail.com");
        userRequest.setPassword("pass@123");

        UserRegister mockResponse = new UserRegister();
        mockResponse.setId(1L);
        mockResponse.setEmail("test@gmail.com");

        when(userRegisterService.insertUserRegister(any(UserRequestDto.class))).thenReturn(mockResponse);

        mockMvc.perform(post("/userregisters")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userRequest)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    void testGetUserDetails_Success() throws Exception {
        Long id = 1L;
        UserDataResponse mockUser = new UserDataResponse();
        mockUser.setId(id);
        mockUser.setFirstName("Alice");

        when(userRegisterService.getUserById(id)).thenReturn(mockUser);

        mockMvc.perform(get("/userdetails/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Data Fetched Successfully"));
    }

    @Test
    void testUserLogin() throws Exception {
        UserRequestDto userDto = new UserRequestDto();
        userDto.setEmail("abc@gmail.com");
        userDto.setPassword("12345");

        UserRegister mockUser = new UserRegister();
        mockUser.setId(1L);
        mockUser.setEmail("abc@gmail.com");

        when(userRegisterService.checkUserLogin(any(UserRequestDto.class))).thenReturn(mockUser);

        mockMvc.perform(post("/userlogin")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userDto)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    void testCreateUserRegisterUploadFiles_Success() throws Exception {
        UserRequestDto userRequest = new UserRequestDto();
        userRequest.setEmail("upload@gmail.com");
        userRequest.setPassword("file@123");

        UserRegister mockUser = new UserRegister();
        mockUser.setId(10L);
        mockUser.setEmail("upload@gmail.com");

        String jsonData = objectMapper.writeValueAsString(userRequest);

        MockMultipartFile filePart = new MockMultipartFile(
                "files",
                "test.txt",
                "text/plain",
                "Sample file content".getBytes(StandardCharsets.UTF_8)
        );

        when(userRegisterService.uploadMultiUserRegister(any(UserRequestDto.class),
                any(org.springframework.web.multipart.MultipartFile[].class)))
                .thenReturn(mockUser);

        mockMvc.perform(multipart("/uploaddatamultipathfile")
                        .file(filePart)
                        .param("jsonData", jsonData)
                        .contentType(MediaType.MULTIPART_FORM_DATA))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("success"))
                .andExpect(jsonPath("$.statusCode").value(HttpURLConnection.HTTP_CREATED))
                .andExpect(jsonPath("$.message").value("user data and files saved successfully"));
    }

    @Test
    void testGetAllUserDetails() throws Exception {
        UserRegister user1 = new UserRegister();
        user1.setId(1L);
        user1.setEmail("abc@gmail.com");

        UserRegister user2 = new UserRegister();
        user2.setId(2L);
        user2.setEmail("xyz@gmail.com");

        List<UserRegister> users = Arrays.asList(user1, user2);

        when(userRegisterService.getAllUsersData()).thenReturn(users);

        mockMvc.perform(get("/alluserdetails"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().json(objectMapper.writeValueAsString(
                        new ResponseMessage(
                                HttpURLConnection.HTTP_OK,
                                Constants.SUCCESS,
                                "Data Fetched Successfully",
                                users
                        )
                )));
    }
}
