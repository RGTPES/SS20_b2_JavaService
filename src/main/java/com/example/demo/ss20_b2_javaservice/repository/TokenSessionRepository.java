package com.example.demo.ss20_b2_javaservice.repository;

import com.example.demo.ss20_b2_javaservice.entity.Account;
import com.example.demo.ss20_b2_javaservice.entity.TokenSession;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TokenSessionRepository extends JpaRepository<TokenSession, Long> {

    Optional<TokenSession> findByRefreshTokenValue(String refreshTokenValue);

    List<TokenSession> findByAccount(Account account);
}
