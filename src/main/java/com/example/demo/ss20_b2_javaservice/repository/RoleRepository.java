package com.example.demo.ss20_b2_javaservice.repository;

import com.example.demo.ss20_b2_javaservice.entity.Role;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByRoleName(String roleName);
}
