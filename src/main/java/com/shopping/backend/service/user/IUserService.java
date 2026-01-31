package com.shopping.backend.service.user;

import com.shopping.backend.dto.UserDto;
import com.shopping.backend.model.User;
import com.shopping.backend.request.CreateUserRequest;
import com.shopping.backend.request.UserUpdateRequest;

public interface IUserService {

    User getUserById(Long userId);
    User createUser(CreateUserRequest request);
    User updateUser(UserUpdateRequest request, Long userId);
    void deleteUser(Long userId);

    UserDto convertUserToDto(User user);
}
