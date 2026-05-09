package com.example.krishna_api.repo;

import com.example.krishna_api.model.UserDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<UserDetail,Long> {
    Optional<UserDetail> findByEmail(String email);
}
