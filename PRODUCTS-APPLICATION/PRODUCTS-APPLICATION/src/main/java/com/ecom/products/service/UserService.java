package com.ecom.products.service;

import com.ecom.products.dto.UsersDto;
import com.ecom.products.entity.Users;
import com.ecom.products.repository.UsersRepository;
import io.micrometer.observation.ObservationFilter;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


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


    public List<Users> fetchAllUser() {
        return usersRepository.findAll();
    }


    public Optional<Users> fetchUser(Long id) {
        return usersRepository.findById(id);
    }


    public boolean updateUser(Long id, Users updateUser) {
        return  usersRepository.findById(id)
                .map(existingUser ->{
                    existingUser.setFirstName(updateUser.getFirstName());
                    usersRepository.save(existingUser);
   return true;
                }).orElse(false);
    }


    public void deleteById(Long id) {
        usersRepository.deleteById(id);

    }
}