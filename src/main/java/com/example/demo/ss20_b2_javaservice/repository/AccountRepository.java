package com.example.demo.ss20_b2_javaservice.repository;

import com.example.demo.ss20_b2_javaservice.entity.Account;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByUsername(String username);
}
