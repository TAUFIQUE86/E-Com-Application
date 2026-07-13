package com.ecom.products.controller;

import com.ecom.products.dto.UsersDto;
import com.ecom.products.entity.Users;
import com.ecom.products.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/product")
@RequiredArgsConstructor
@Slf4j
public class UserController {
    
    private final UserService userService;


    // http://localhost:8081/api/v1/product/create
    @PostMapping("/create")
    public ResponseEntity<UsersDto> createUser(@RequestBody UsersDto usersDto) {


        UsersDto createdUser = userService.createUser(usersDto);
        log.warn("User created successfully");

        return ResponseEntity.ok(createdUser);
    }


}
