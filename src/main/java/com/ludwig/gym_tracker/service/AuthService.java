package com.ludwig.gym_tracker.service;

import com.ludwig.gym_tracker.dao.UserDao;
import com.ludwig.gym_tracker.model.User;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserDao userDao;
    public AuthService(UserDao userDao) { this.userDao = userDao; }

    public int createUser(String username, String rawPassword) {
        String cleanUsername = username.trim();
        String cleanPassword = rawPassword.trim();

        try {
            String hash = BCrypt.hashpw(cleanPassword, BCrypt.gensalt(10));
            return userDao.insertUser(cleanUsername, hash);
        } catch (DuplicateKeyException e) {
            throw new IllegalArgumentException("Username already taken");
        }
    }

    public boolean login(String username, String rawPassword) {
        return userDao.findPasswordHash(username)
                .map(hash -> BCrypt.checkpw(rawPassword, hash))
                .orElse(false);
    }

    public User getUserById(int userId) {
        return userDao.findUserById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }
}
