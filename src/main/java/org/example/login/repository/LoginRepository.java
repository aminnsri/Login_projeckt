package org.example.login.repository;
import org.example.login.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LoginRepository  extends JpaRepository<User,Long>{
    Optional<User> findByname(String name);
    boolean existsByName(String name);
}
