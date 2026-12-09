package com.carepulse.service;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.carepulse.entity.UserAccount;
import com.carepulse.repository.UserAccountRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    
    private final UserAccountRepository repository;

    public CustomUserDetailsService(
            UserAccountRepository repository) {
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(
            String username)
            throws UsernameNotFoundException {

        UserAccount user =
            repository.findByUsername(username)
            .orElseThrow(() ->
                new UsernameNotFoundException(
                    "User not found"));

        return User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .authorities(
                    "ROLE_" + user.getRole().name()
                )
                .build();
    }
}