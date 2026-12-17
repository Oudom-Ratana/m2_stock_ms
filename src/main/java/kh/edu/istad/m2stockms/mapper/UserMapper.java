package kh.edu.istad.m2stockms.mapper;

import kh.edu.istad.m2stockms.dto.UserCreateRequest;
import kh.edu.istad.m2stockms.dto.UserResponse;
import kh.edu.istad.m2stockms.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse mapUserToUserResponse(User user);
    User mapUserCreateRequestToUser(UserCreateRequest request);
}


