package com.ideasorganizer.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ideasorganizer.backend.model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query("FROM User user WHERE user.email = :email")
    Optional<User> findByEmail(@Param("email") String email);

    @Modifying
    @Query("UPDATE User user SET user.password = :newPassword WHERE user.id = :id")
    int updatePassword(@Param("id") Long id, @Param("newPassword") String newPassword);
}
