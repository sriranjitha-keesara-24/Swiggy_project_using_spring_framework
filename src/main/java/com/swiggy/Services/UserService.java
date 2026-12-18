package com.swiggy.Services;

import java.util.Collections;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.UserDetailsService;

import com.swiggy.Repository.UserRepository;
import com.swiggy.UserAuthentication.UserEntityRegister;
import com.swiggy.UserAuthentication.UserLogin;
import com.swiggy.UserAuthentication.UserRegister;

@Service
public class UserService implements UserDetailsService {
    @Autowired
    UserRepository userRepository;

    // Write the Business Logics here
    // Register business logic
    public String createRegister(UserRegister userRegister) {
        UserEntityRegister entity = new UserEntityRegister();
        entity.setEmail(userRegister.getEmail());
        entity.setUserName(userRegister.getUserName());
        entity.setPassword(userRegister.getPassword());
        entity.setContactNumber(userRegister.getContactNumber());
        userRepository.save(entity);
        return "Registed Successfully";
    }

    // User Login business logic
    public String Login(UserLogin userLogin) {
        UserEntityRegister login = userRepository.findByEmailAndPassword(userLogin.getEmail(), userLogin.getPassword());
        if (login != null) {
            return "Login Successfully";
        }
        return "Invalid Email or Password";
    }

    @Override
    public UserDetails loadUserByUsername(String emailId)
            throws UsernameNotFoundException {

        Optional<UserEntityRegister> user = userRepository.findById(emailId);

        UserEntityRegister userEntity = user.orElseThrow(
                () -> new UsernameNotFoundException("EmailId Not Found"));

        return User.withUsername(userEntity.getEmail())
                .password(userEntity.getPassword())
                .authorities(Collections.emptyList())
                .build();
    }
}
