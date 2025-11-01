// package: com.example.demo.controller

package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.example.demo.entity.UserRegister;
import com.example.demo.service.UserRegisterService;

@Controller
public class GraphController {

    @Autowired
    private UserRegisterService userRegisterService;

    @QueryMapping
    public List<UserRegister> getAllUsers() {
        List<UserRegister>allusers= userRegisterService.getAllUsers();
        return allusers;
    }

    @QueryMapping
    public UserRegister getUserGraphQlById(@Argument Long id) {
        return userRegisterService.getUserGraphQlById(id).orElse(null);
    }

    @MutationMapping
    public UserRegister createUser(
            @Argument String firstName,
            @Argument String lastName,
            @Argument String email,
            @Argument String password,
            @Argument Long contactId) {

        UserRegister user = new UserRegister();
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setPassword(password);
        user.setContactId(contactId);

        return userRegisterService.createUser(user);
    }

    @MutationMapping
    public UserRegister updateUser(
            @Argument Long id,
            @Argument String firstName,
            @Argument String lastName,
            @Argument String email,
            @Argument String password,
            @Argument Long contactId) {

        UserRegister updatedUser = new UserRegister();
        if (firstName != null) updatedUser.setFirstName(firstName);
        if (lastName != null) updatedUser.setLastName(lastName);
        if (email != null) updatedUser.setEmail(email);
        if (password != null) updatedUser.setPassword(password);
        if (contactId != null) updatedUser.setContactId(contactId);

        return userRegisterService.updateUser(id, updatedUser);
    }

    @MutationMapping
    public Boolean deleteUser(@Argument Long id) {
        return userRegisterService.deleteUser(id);
    }
}
