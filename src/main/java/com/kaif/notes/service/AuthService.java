package com.kaif.notes.service;

import com.kaif.notes.entity.User;

public interface AuthService {
    String register(User user);
    String login(String email, String password);
}
