package com.mrearsbig.r2dbc.entity;

import java.time.LocalDate;
import java.util.UUID;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)

@Table("users")
public class UserEntity {
    @Id
    private UUID id;
    private String firstName;
    private String lastName;
    private String document;
    private LocalDate birthdate;
    private String address;
    private String phoneNumber;
    private String email;
    private String password;
    private Double baseSalary;
    private Integer role;
}
