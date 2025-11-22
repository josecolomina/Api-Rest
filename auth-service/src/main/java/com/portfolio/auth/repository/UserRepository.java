package com.portfolio.auth.repository;

import com.portfolio.auth.model.UserCredential;
import org.springframework.stereotype.Repository;

import java.util.Optional;

public interface UserRepository {
    Optional<UserCredential> findByUsername(String username);
    UserCredential save(UserCredential user);
}
