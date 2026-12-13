package com.docuvault.plm_backend.repository;

import com.docuvault.plm_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    // spring reads the method name and writes:
    // select * from users where email = ?
    Optional<User> findByEmail(String email);
}
