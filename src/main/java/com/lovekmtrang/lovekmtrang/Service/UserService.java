package com.lovekmtrang.lovekmtrang.Service;

import com.lovekmtrang.lovekmtrang.Entity.User;

import java.util.Optional;

public interface UserService {
    Optional<User> findbyUsername(String username);

    User getByUsernameOrThrow(String username);

    User updateDisplayName( String username, String newDisplayName);

    void changePassword(String username, String oldPassword, String newpassword);
}
