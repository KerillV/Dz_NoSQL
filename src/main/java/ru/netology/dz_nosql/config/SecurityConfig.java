package ru.netology.dz_nosql.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

//@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true, securedEnabled = true, jsr250Enabled = true)
@Configuration
public class SecurityConfig {

    @Bean // шифруем пароли через отдельный бин
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService() { // Сервер авторизации
        UserDetails admin = User.builder()
                .username("admin")
                .password("{noop}admin") // {noop} без шифрования для теста
                .roles("READ", "WRITE", "DELETE") // ROLE_ роли придумываем сами согласно своего проекта
                .build();

        UserDetails user = User.builder()
                .username("user")
                .password("{noop}user")
                .roles("READ")
                .build();

        UserDetails auditor = User.builder()
                .username("auditor")
                .password("{noop}auditor")
                .roles("READ", "WRITE")
                .build();

        return new InMemoryUserDetailsManager(admin, user);
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.formLogin(Customizer.withDefaults())   // Стандартная форма логина
                .logout(Customizer.withDefaults())     // Стандартный выход
                .authorizeHttpRequests(authorization -> authorization
                        .requestMatchers("/api/users/search-by-name/**").permitAll() // открытый доступ
                        .anyRequest().authenticated());  // все остальное защищено и требует авторизации

        return http.build();
    }

}
