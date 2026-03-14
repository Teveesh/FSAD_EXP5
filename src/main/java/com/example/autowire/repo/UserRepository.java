package com.example.autowire.repo;

import com.example.autowire.model.User;

public interface UserRepository {
    void save(User user);
    int count();
}
