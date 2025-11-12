package com.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.user.entity.UserLogin;

public interface UserLoginRepository extends JpaRepository<UserLogin, String> {

}
