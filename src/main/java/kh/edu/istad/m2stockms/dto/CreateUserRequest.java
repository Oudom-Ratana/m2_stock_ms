package kh.edu.istad.m2stockms.dto;

public record CreateUserRequest(
        String name,
        String username,
        String password
) {
}
