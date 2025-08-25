
package com.pixelarchive.webservice.controller;

import com.pixelarchive.webservice.dto.UserResponse;
import com.pixelarchive.webservice.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/users")
@PreAuthorize("hasRole('ADMIN')")
@CrossOrigin(origins = "*")
public class UserAdminController {

    private final AdminService adminService;

    public UserAdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping
    public List<UserResponse> listUsers() {
        return adminService.findAllUsers();
    }

    @PutMapping("/{username}/lock")
    public ResponseEntity<Void> lockUser(@PathVariable String username) {
        adminService.lockUser(username);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{username}/unlock")
    public ResponseEntity<Void> unlockUser(@PathVariable String username) {
        adminService.unlockUser(username);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{username}")
    public ResponseEntity<Void> deleteUser(@PathVariable String username) {
        adminService.deleteUser(username);
        return ResponseEntity.noContent().build();
    }
}
