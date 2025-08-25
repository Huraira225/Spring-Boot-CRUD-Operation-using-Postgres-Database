package com.postgre_backend.dto;

import lombok.*;

@Getter
@Setter

@Builder
@NoArgsConstructor
@AllArgsConstructor

public class EmployeeDto {
    private long id;
    private String firstName;
    private String lastName;
    private String email;
}
