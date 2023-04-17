package com.basic.security.dao;

import java.util.Optional;

import com.basic.security.entity.User;

public interface UserDao {
    public User addUser(User user);
    public Optional<User> getUserByEmail(String email);
}
