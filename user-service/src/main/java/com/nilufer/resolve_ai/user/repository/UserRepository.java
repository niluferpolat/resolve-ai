package com.nilufer.resolve_ai.user.repository;

import com.nilufer.resolve_ai.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
