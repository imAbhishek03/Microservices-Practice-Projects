package com.auth.config;

import com.auth.entity.User;
import com.auth.repo.UserRepo;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.*;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    private final UserRepo userRepo;

    public SecurityConfig(UserRepo userRepo){
        this.userRepo = userRepo;
    }

    @Bean
    public UserDetailsService userDetailsService(){
        return username -> {
            User u = userRepo.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("Not Found"));
            var authorities = u.getRoles().stream().map(r -> "ROLE_".equals(r) ? new SimpleGrantedAuthority(r) : new SimpleGrantedAuthority(r)).toList();
            return new org.springframework.security.core.userdetails.User(u.getUsername(), u.getPassword(), u.isEnabled(), true, true, true, authorities);
        };
    }

    @Bean
    public AuthenticationManager authenticationManager(UserDetailsService uds){
        return new ProviderManager(new DaoAuthenticationProvider(){{
            setUserDetailsService(uds);
            setPasswordEncoder(passwordEncoder());
        }});
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf((csrf) -> csrf.disable())
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/api/auth/**").permitAll()
                        .anyRequest().authenticated()
                );
        return http.build();
    }
}

