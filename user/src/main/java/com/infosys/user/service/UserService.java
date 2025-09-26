package com.infosys.user.service;

import com.infosys.user.dto.UserDTO;

import java.util.List;

public interface UserService {
    UserDTO createUser(UserDTO dto);
    List<UserDTO> getAllUsers();
    UserDTO getUserById(Long userId);
    void deleteUserById(Long userId);
    UserDTO updateUser(Long userId, UserDTO dto);
}

