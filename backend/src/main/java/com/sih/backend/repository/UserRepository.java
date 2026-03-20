package com.sih.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sih.backend.model.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmailAndPasswordAndStudentIdAndCollege(
            String email,
            String password,
            Integer studentId,
            String college
        );
}