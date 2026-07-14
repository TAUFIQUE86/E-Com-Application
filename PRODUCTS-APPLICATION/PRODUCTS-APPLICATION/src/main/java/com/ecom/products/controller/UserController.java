package com.ecom.products.controller;

import com.ecom.products.dto.UsersDto;
import com.ecom.products.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.catalina.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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


    @GetMapping("/all")
    public ResponseEntity<List<User>> getAllUser() {

        return new ResponseEntity<>(userService.fetchAllUser(), HttpStatus.OK);
    }

    @GetMapping("/api/user/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        return userService.fetchUser()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());

    }

    @PutMapping("/update")
    public ResponseEntity<User>  updateUser(@PathVariable Long id,
                                            @RequestBody User updateUser){

        boolean updated = userService.updateUser(id, updateUser);
        if(updated){
            return ResponseEntity.ok("User added successfully");

        }
        return  ResponseEntity.notFound().build();
    }

    @DeleteMapping("/delete")
    public ResponseEntity<User> deleteUser(@PathVariable Long id){
        userService.deleteById(id);

        return  ResponseEntity.noContent().build();

    }

}
