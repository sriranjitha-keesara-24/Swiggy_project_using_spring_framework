package com.swiggy.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.swiggy.UserAuthentication.UserEntityRegister;

@Repository
public interface UserRepository extends JpaRepository<UserEntityRegister, String> {
    // Find the Data from the Database
    UserEntityRegister findByEmailAndPassword(String email, String password);
}
