package com.demoproject.dreamshoppers.service.user;

import com.demoproject.dreamshoppers.dto.UserDto;
import com.demoproject.dreamshoppers.model.User;
import com.demoproject.dreamshoppers.request.CreateUserRequest;
import com.demoproject.dreamshoppers.request.UpdateUserRequest;

public interface IUserService {

    User getUserById(Long userId);
    User createUser(CreateUserRequest request);
    User updateUser(UpdateUserRequest request, Long userId);
    void deleteUser(Long id);

    UserDto convertToDto(User user);
}
