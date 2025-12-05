package com.example.Ecommerce_Demo.Repository;

import com.example.Ecommerce_Demo.Model.User;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Long> {

    User findByEmail(String email);
}
