package com.ecom.products.dto;

import com.ecom.products.entity.UserRole;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class UsersDto {
     private  Long id;
    private  String firstName;
    private  String lastName;

    private String email;

    private  String phone;

    private UserRole role= UserRole.Admin;
    private  AddressDto addressDto;

    @CreationTimestamp
    private LocalDateTime createdDate;

    @UpdateTimestamp
    private LocalDateTime updatedDate;

}
