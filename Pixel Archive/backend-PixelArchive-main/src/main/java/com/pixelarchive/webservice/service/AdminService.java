
package com.pixelarchive.webservice.service;

import com.pixelarchive.webservice.dto.UserResponse;

import java.util.List;

public interface AdminService {
    List<UserResponse> findAllUsers();
    void lockUser(String username);
    void unlockUser(String username);
    void deleteUser(String username);
}

