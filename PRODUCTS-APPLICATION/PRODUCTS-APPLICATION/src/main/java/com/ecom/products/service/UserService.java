package com.ecom.products.service;

import com.ecom.products.dto.UsersDto;
import com.ecom.products.entity.Users;
import com.ecom.products.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;



@Service
@RequiredArgsConstructor
public class UserService implements UserServiceInterface {

    private final UsersRepository usersRepository;


    public UsersDto createUser(UsersDto usersDto) {
        // 1. Convert DTO -> Entity
        Users user = new Users();
        user.setFirstName(usersDto.getFirstName());
        user.setLastName(usersDto.getLastName());

        // 2. Save Entity via Repository
        Users savedUser = usersRepository.save(user);

        // 3. Convert Entity -> DTO and return
        UsersDto responseDto = new UsersDto();
        responseDto.setId(savedUser.getId());
        responseDto.setFirstName(savedUser.getFirstName());
        responseDto.setLastName(savedUser.getLastName());

        return responseDto;
    }
}