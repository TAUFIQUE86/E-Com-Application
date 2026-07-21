package com.ecom.products.service;

import com.ecom.products.dto.AddressDto;
import com.ecom.products.dto.UserRequest;
import com.ecom.products.dto.UserResponse;
import com.ecom.products.dto.UsersDto;
import com.ecom.products.entity.Address;
import com.ecom.products.entity.Users;
import com.ecom.products.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
@Slf4j
public class UserService implements UserServiceInterface {

    private final UsersRepository usersRepository;

    public UserResponse createUser(UserRequest request) {
        Users user = mapToEntity(request);
        Users savedUser = usersRepository.save(user);
        return mapToResponse(savedUser);
    }

    public Optional<UserResponse> fetchUser(Long id) {
        return usersRepository.findById(id).map(this::mapToResponse);
    }

    public List<UserResponse> fetchAllUser() {
        return usersRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    public Optional<UserResponse> updateUser(Long id, UserRequest request) {
        return usersRepository.findById(id).map(existingUser -> {
            existingUser.setFirstName(request.getFirstName());
            existingUser.setLastName(request.getLastName());
            existingUser.setEmail(request.getEmail());
            existingUser.setPhone(request.getPhone());

            if (request.getAddressDto() != null) {
                AddressDto addressDto = request.getAddressDto();
                Address address = new Address();
                address.setStreet(addressDto.getStreet());
                address.setCity(addressDto.getCity());
                address.setState(addressDto.getState());
                address.setCountry(addressDto.getCountry());
                address.setZipcode(addressDto.getZipcode());
                existingUser.setAddress(address);
            }

            Users updated = usersRepository.save(existingUser);
            return mapToResponse(updated);
        });
    }




    public void deleteById(Long id) {
        usersRepository.deleteById(id);

    }


    private UserResponse mapToResponse(Users user) {
        UserResponse dto = new UserResponse();
        dto.setId(user.getId().toString());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        dto.setRole(user.getRole());

        if (user.getAddress() != null) {
            AddressDto addressDto = new AddressDto();
            addressDto.setId(user.getAddress().getId());
            addressDto.setStreet(user.getAddress().getStreet());
            addressDto.setCity(user.getAddress().getCity());
            addressDto.setState(user.getAddress().getState());
            addressDto.setCountry(user.getAddress().getCountry());
            addressDto.setZipcode(user.getAddress().getZipcode());
            dto.setAddressDto(addressDto);
        }
        return dto;
    }

    private Users mapToEntity(UserRequest request) {
        Users user = new Users();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());

        if (request.getAddressDto() != null) {
            AddressDto addressDto = request.getAddressDto();
            Address address = new Address();
            address.setStreet(addressDto.getStreet());
            address.setCity(addressDto.getCity());
            address.setState(addressDto.getState());
            address.setCountry(addressDto.getCountry());
            address.setZipcode(addressDto.getZipcode());
            user.setAddress(address);
        }
        return user;
    }


}