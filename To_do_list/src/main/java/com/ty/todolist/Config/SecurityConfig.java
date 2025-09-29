package com.ty.todolist.Config; 

import com.ty.todolist.Repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.userdetails.User; // Import the User from Spring Security

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    // Inject the Repository to look up users
    private final UserRepository userRepository;

    public SecurityConfig(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Defines the password hashing mechanism (BCrypt is standard)
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Loads user details from the database
    @Bean
    public UserDetailsService userDetailsService() {
        return username -> {
            com.ty.todolist.Entity.User appUser = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
            
            // Build Spring Security's User object from our custom appUser
            return User.builder()
                .username(appUser.getUsername())
                .password(appUser.getPassword()) // Stored HASHED password
                .roles("USER")
                .build();
        };
    }
    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()
            .authorizeHttpRequests(authorize -> authorize
                // Public access for sign-up, login, and static resources
                .requestMatchers("/", "/login.html", "/register", "/css/**", "/js/**").permitAll() 
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login.html")
                .loginProcessingUrl("/authenticate")
                .defaultSuccessUrl("/index.html", true)
                .permitAll()
            )
            .logout(logout -> logout
                .permitAll());
        return http.build();
    }
}