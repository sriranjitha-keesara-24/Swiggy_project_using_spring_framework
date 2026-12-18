package com.swiggy.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.swiggy.Security.Jwt_security;
import com.swiggy.Services.UserService;
import com.swiggy.UserAuthentication.UserLogin;
import com.swiggy.UserAuthentication.UserRegister;

@RestController
@RequestMapping("/user-account")
public class UserController {

    @Autowired
    UserService userService;

    @Autowired
    Jwt_security jwt_security;

    // Call the Business logice and connect with the http requests. The Http
    // requests are process here only
    @PostMapping("/create")
    public String createRegister(@RequestBody UserRegister userRegister) {
        String response = userService.createRegister(userRegister);
        return response;
    }

    // User Login

    @PostMapping("/login")
    public String Login(@RequestBody UserLogin userLogin) {
        String login = userService.Login(userLogin);
        return login;
    }

    // Get the Token
    @GetMapping("/get/token")
    public String getToken() {
        return jwt_security.createJwtToken("ranjitha@gmail.com");
    }

    // Validate the Token
    @GetMapping("/validate")
    public boolean validateToken(@RequestHeader("token") String token) {
        return jwt_security.validateToken("ranjitha@gmail.com", token);
    }
}
