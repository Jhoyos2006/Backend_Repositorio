package com.eam.JJO.JJH.y.DAA.repository;

import com.eam.JJO.JJH.y.DAA.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);


    @Query("SELECT COUNT(u) FROM User u WHERE u.status = 'ACTIVE'")
    Long countByStatus(String active);
}