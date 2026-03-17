package org.example.ps44700_letrieuquocvinh_lab1.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder pe){

        String password = pe.encode("123");

        UserDetails user1 = User
                .withUsername("user@gmail.com")
                .password(password)
                .roles("USER")
                .build();

        UserDetails user2 = User
                .withUsername("admin@gmail.com")
                .password(password)
                .roles("ADMIN")
                .build();

        UserDetails user3 = User
                .withUsername("both@gmail.com")
                .password(password)
                .roles("USER","ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user1,user2,user3);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth

                        // KHÔNG CẦN LOGIN
                        .requestMatchers("/", "/login", "/poly/url0").permitAll()

                        // USER
                        .requestMatchers("/poly/url1").hasRole("USER")

                        // ADMIN
                        .requestMatchers("/poly/url2").hasRole("USER    ")

                        // USER hoặc ADMIN
                        .requestMatchers("/poly/url3").hasAnyRole("USER","ADMIN")

                        // chỉ cần login
                        .requestMatchers("/poly/url4").authenticated()

                        .anyRequest().authenticated()
                )

                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/", true)
                        .permitAll()
                )

                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/")
                );

        return http.build();
    }
}