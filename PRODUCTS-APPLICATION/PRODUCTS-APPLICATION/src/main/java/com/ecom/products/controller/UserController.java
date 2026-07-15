package com.ecom.products.controller;

import com.ecom.products.dto.UsersDto;
import com.ecom.products.entity.Users;
import com.ecom.products.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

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

    // http://localhost:8081/api/v1/product/all
    @GetMapping("/all")
    public ResponseEntity<List<Users>> getAllUser() {

        return new ResponseEntity<>(userService.fetchAllUser(), HttpStatus.OK);
    }

    // http://localhost:8081/api/v1/product/1
    @GetMapping("/user/{id}")
    public ResponseEntity<Users> getUser(@PathVariable Long id) {
        return userService.fetchUser(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
//        return  null;

    }

    // http://localhost:8081/api/v1/product/update/1
    @PutMapping("/update/{id}")
    public ResponseEntity<Users>  updateUser(@PathVariable Long id,
                                            @RequestBody Users updateUser){

        boolean updated = userService.updateUser(id, (Users) updateUser);
        if(updated){
//            return ResponseEntity.ok("User added successfully");
            return  ResponseEntity.accepted().build();

        }
        return  ResponseEntity.notFound().build();
    }

    // http://localhost:8081/api/v1/product/delete/2
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Users> deleteUser(@PathVariable Long id){
        userService.deleteById(id);

        return  ResponseEntity.ok().build();

    }

}
