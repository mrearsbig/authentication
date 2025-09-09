package com.mrearsbig.api.dto.user;

import java.time.LocalDate;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {
    @NotBlank(message = "The name is required")
    private String firstName;

    @NotBlank(message = "The last name is required")
    private String lastName;

    @NotBlank(message = "The document is required")
    private String document;
    
    private LocalDate birthdate;
    private String address;
    private String phoneNumber;

    @NotBlank(message = "The email is required")
    @Email(message = "The email format is invalid")
    private String email;

    @NotBlank(message = "The password is required")
    @Size(min = 8, max = 100, message = "The password must be between 8 and 100 characters")
    private String password;

    @NotNull(message = "The salary is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Salary must be between 0 and 15,000,000")
    @DecimalMax(value = "15000000.0", inclusive = true, message = "Salary must be between 0 and 15,000,000")
    private Double baseSalary;

    @NotNull(message = "The role is required")
    private Integer role;
}
