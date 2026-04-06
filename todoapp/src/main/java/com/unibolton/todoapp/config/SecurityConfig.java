package com.unibolton.todoapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.Customizer;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Το κλείνουμε προσωρινά για να μπορούμε να κάνουμε εύκολα τεστ
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/tasks/**").permitAll() // Για το τεστ μας, αφήνουμε ανοιχτή την πόρτα στα tasks
                .requestMatchers("/api/admin/**").hasRole("ADMIN") // Εδώ μπαίνουν ΜΟΝΟ οι Admins (RBAC)
                .anyRequest().authenticated()
            )
            .httpBasic(Customizer.withDefaults()); // Χρήση βασικής πιστοποίησης

        return http.build();
    }

    // Το εργαλείο που κρυπτογραφεί τους κωδικούς στη βάση δεδομένων (Απαραίτητο για το Report σου!)
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}