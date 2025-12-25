package com.Prashant.RestAPIs.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AddStudentRequestDto {

    @NotBlank(message = "Name is Required")
    @Size(min = 3,max = 30)
    private String name;

    @Email
    @NotBlank(message = "Email is Required")
    private String email;
}
