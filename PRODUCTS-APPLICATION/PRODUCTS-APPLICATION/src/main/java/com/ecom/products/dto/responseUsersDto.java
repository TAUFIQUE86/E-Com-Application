package com.ecom.products.dto;

import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class responseUsersDto  {

    private String message;
    private int status;
    private LocalDateTime dateTime;

}
