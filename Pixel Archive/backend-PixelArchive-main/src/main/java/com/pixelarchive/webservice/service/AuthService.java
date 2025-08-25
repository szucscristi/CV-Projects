package com.pixelarchive.webservice.service;

import com.pixelarchive.webservice.dto.*;
public interface AuthService {
    AuthResponse login(AuthRequest req);
    void register(RegisterRequest req);
}
