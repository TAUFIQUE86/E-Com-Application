package com.ecom.products.service;

import com.ecom.products.dto.UsersDto;
import io.micrometer.observation.ObservationFilter;
import org.apache.catalina.User;

import java.util.List;

public interface UserServiceInterface {

    public UsersDto createUser(UsersDto usersDto); 
    List<User> fetchAllUser();

    ObservationFilter fetchUser();

    boolean updateUser(Long id, User updateUser);

    void deleteById(Long id);
}
