package com.portfolio.auth.repository;

import com.portfolio.auth.model.UserCredential;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * In-memory implementation of UserRepository.
 * In a production environment, this would be replaced by JpaRepository connecting to a database.
 */
@Repository
public class InMemoryUserRepository implements UserRepository {

    private final Map<String, UserCredential> storage = new ConcurrentHashMap<>();

    @Override
    public Optional<UserCredential> findByUsername(String username) {
        return Optional.ofNullable(storage.get(username));
    }

    @Override
    public UserCredential save(UserCredential user) {
        storage.put(user.getUsername(), user);
        return user;
    }
}
