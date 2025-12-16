package com.example.secutiry.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity //so it doesn't choose default config on this
public class SecutiryConfig {


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)throws Exception{
        return http.build();
//                .csrf(csrf -> csrf.disable())
//
//                //IF_REQUIRED cuz were using the basic Auth
//                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
//                )
//
//
//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/api/v1/auth/register").permitAll()
//                        .anyRequest().authenticated()
//                )
//                .logout(logout -> logout
//                        .logoutUrl("/api/v1/auth/logout")
//                        //اسم الكوكيز بناء على الفرونتاند ف احنا ناخ> الاسم من postman
//                        .deleteCookies("JSESSIONID")
//                        .invalidateHttpSession(true)
//                )
//                .httpBasic(basic -> {})
//                .build();
    }


    @Bean
    public PasswordEncoder PasswordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
