package com.example.demo.serviceimpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.io.IOException;
import java.util.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.entity.FileEntity;
import com.example.demo.entity.UserRegister;
import com.example.demo.model.UserDataResponse;
import com.example.demo.model.UserRequestDto;
import com.example.demo.repoitory.FileRepository;
import com.example.demo.repoitory.UserRegisterRepo;

import java.util.Base64;

public class UserRegisterServiceImplTest {

    @Mock
    private UserRegisterRepo userRegisterRepo;

    @Mock
    private FileRepository fileRepository;

    @InjectMocks
    private UserRegisterServiceimpl userRegisterService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    // 1️⃣ insertUserRegister()
    @Test
    public void testInsertUserRegister_Success() {
        // Fake user input (acts like request data)
        UserRequestDto dto = new UserRequestDto();
        dto.setFirstName("John");
        dto.setLastName("Doe");
        dto.setEmail("john@example.com");
        dto.setPassword("12345");
        dto.setContactId(100L);

        // Fake DB save output
        UserRegister fakeDbUser = new UserRegister();
        fakeDbUser.setId(1L);
        fakeDbUser.setEmail(dto.getEmail());
        fakeDbUser.setFirstName(dto.getFirstName());
        fakeDbUser.setLastName(dto.getLastName());
        fakeDbUser.setPassword(Base64.getEncoder().encodeToString("12345".getBytes()));

        when(userRegisterRepo.save(any(UserRegister.class))).thenReturn(fakeDbUser);

        // Call service
        UserRegister result = userRegisterService.insertUserRegister(dto);

        // Assertions
        assertNotNull(result);
        assertEquals("john@example.com", result.getEmail());
        assertEquals("John", result.getFirstName());
        assertEquals(fakeDbUser.getPassword(), result.getPassword());
        verify(userRegisterRepo, times(1)).save(any(UserRegister.class));
    }

    // 2️⃣ getUserById()
    @Test
    public void testGetUserById_Found() {
        // Fake DB object
        UserRegister fakeUser = new UserRegister();
        fakeUser.setId(1L);
        fakeUser.setFirstName("Alice");
        fakeUser.setLastName("Smith");
        fakeUser.setEmail("alice@example.com");

        when(userRegisterRepo.findById(1L)).thenReturn(Optional.of(fakeUser));

        UserDataResponse result = userRegisterService.getUserById(1L);

        assertNotNull(result);
        assertEquals("alice@example.com", result.getEmail());
        assertEquals("Alice", result.getFirstName());
        verify(userRegisterRepo, times(1)).findById(1L);
    }

    @Test
    public void testGetUserById_NotFound() {
        when(userRegisterRepo.findById(1L)).thenReturn(Optional.empty());

        UserDataResponse result = userRegisterService.getUserById(1L);

        assertNull(result);
        verify(userRegisterRepo, times(1)).findById(1L);
    }

    // 3️ checkUserLogin()
    @Test
    public void testCheckUserLogin_ValidCredentials() {
        UserRequestDto dto = new UserRequestDto();
        dto.setEmail("test@example.com");
        dto.setPassword("secret");

        UserRegister fakeUser = new UserRegister();
        fakeUser.setEmail("test@example.com");
        fakeUser.setPassword(Base64.getEncoder().encodeToString("secret".getBytes()));

        when(userRegisterRepo.findByEmail("test@example.com")).thenReturn(fakeUser);

        UserRegister result = userRegisterService.checkUserLogin(dto);

        assertNotNull(result);
        assertEquals("test@example.com", result.getEmail());
        verify(userRegisterRepo, times(1)).findByEmail("test@example.com");
    }

    @Test
    public void testCheckUserLogin_InvalidPassword() {
        UserRequestDto dto = new UserRequestDto();
        dto.setEmail("test@example.com");
        dto.setPassword("wrongpass");

        UserRegister fakeUser = new UserRegister();
        fakeUser.setEmail("test@example.com");
        fakeUser.setPassword(Base64.getEncoder().encodeToString("correctpass".getBytes()));

        when(userRegisterRepo.findByEmail("test@example.com")).thenReturn(fakeUser);

        UserRegister result = userRegisterService.checkUserLogin(dto);

        assertNull(result);
        verify(userRegisterRepo, times(1)).findByEmail("test@example.com");
    }

    // 4️ getAllUsers()
    @Test
    public void testGetAllUsers() {
        // Fake DB output
        UserRegister u1 = new UserRegister();
        u1.setEmail("a@gmail.com");
        UserRegister u2 = new UserRegister();
        u2.setEmail("b@gmail.com");

        when(userRegisterRepo.findAll()).thenReturn(Arrays.asList(u1, u2));

        List<UserRegister> result = userRegisterService.getAllUsers();

        assertNotNull(result);
        assertEquals(2, result.size());
        verify(userRegisterRepo, times(1)).findAll();
    }

    // 5️ uploadMultiUserRegister()
    @Test
    public void testUploadMultiUserRegister_Success() throws IOException {
        UserRequestDto dto = new UserRequestDto();
        dto.setFirstName("Bob");
        dto.setLastName("Marley");
        dto.setEmail("bob@example.com");
        dto.setPassword("music");
        dto.setContactId(200L);

        MultipartFile mockFile = mock(MultipartFile.class);
        when(mockFile.getOriginalFilename()).thenReturn("file.txt");
        when(mockFile.getContentType()).thenReturn("text/plain");
        when(mockFile.getBytes()).thenReturn("dummy content".getBytes());

        // Fake DB save behavior
        UserRegister fakeUser = new UserRegister();
        fakeUser.setEmail("bob@example.com");
        FileEntity fakeFile = new FileEntity();
        fakeFile.setFileName("file.txt");

        when(userRegisterRepo.save(any(UserRegister.class))).thenReturn(fakeUser);
        when(fileRepository.save(any(FileEntity.class))).thenReturn(fakeFile);

        UserRegister result = userRegisterService.uploadMultiUserRegister(dto, new MultipartFile[]{mockFile});

        assertNotNull(result);
        assertEquals("bob@example.com", result.getEmail());
        verify(userRegisterRepo, times(1)).save(any(UserRegister.class));
        verify(fileRepository, times(1)).save(any(FileEntity.class));
    }

    // 6️ deleteUser()
    @Test
    public void testDeleteUser_Success() {
        when(userRegisterRepo.existsById(1L)).thenReturn(true);

        boolean result = userRegisterService.deleteUser(1L);

        assertTrue(result);
        verify(userRegisterRepo, times(1)).deleteById(1L);
    }

    @Test
    public void testDeleteUser_NotFound() {
        when(userRegisterRepo.existsById(2L)).thenReturn(false);

        boolean result = userRegisterService.deleteUser(2L);

        assertFalse(result);
        verify(userRegisterRepo, never()).deleteById(anyLong());
    }

    // 7️ getAllUsersData()
    @Test
    public void testGetAllUsersData() {
        UserRegister fake1 = new UserRegister();
        fake1.setEmail("user1@gmail.com");
        UserRegister fake2 = new UserRegister();
        fake2.setEmail("user2@gmail.com");

        when(userRegisterRepo.findAll()).thenReturn(Arrays.asList(fake1, fake2));

        List<UserRegister> result = userRegisterService.getAllUsersData();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("user1@gmail.com", result.get(0).getEmail());
        assertEquals("user2@gmail.com", result.get(1).getEmail());
        verify(userRegisterRepo, times(1)).findAll();
    }
}
