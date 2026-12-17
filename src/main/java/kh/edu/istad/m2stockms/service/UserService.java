package kh.edu.istad.m2stockms.service;

import kh.edu.istad.m2stockms.dto.UserCreateRequest;
import kh.edu.istad.m2stockms.dto.UserResponse;
import kh.edu.istad.m2stockms.dto.UserUpdateRequest;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {
    Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize);
    List<UserResponse> getAll();
    UserResponse getById(UUID id);
    UserResponse create(UserCreateRequest request);
//    void deleteById(UUID id);
    UserResponse updateById(UUID id, UserUpdateRequest update);
    void deleteById(UUID id);

}
