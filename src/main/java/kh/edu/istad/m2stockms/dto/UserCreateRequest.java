package kh.edu.istad.m2stockms.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record UserCreateRequest(
        @NotEmpty
        @Size(min = 3, max = 40)
        String name,
        @NotEmpty
        @Size(min = 5, max = 40)
        String username,
        @NotBlank
        @Size(min = 10, max = 40)
        String password
) {
}
