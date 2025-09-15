package ru.netology.dz_nosql.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.web.bind.annotation.*;
import ru.netology.dz_nosql.model.User;
import ru.netology.dz_nosql.service.UserService;

import java.util.List;
import java.util.Optional;

@EnableGlobalMethodSecurity(prePostEnabled=true)
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    // Получить список всех пользователей
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // Найти пользователя по ID
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable String id) {
        Optional<User> user = userService.getUserById(id);
        return user.map(value -> ResponseEntity.ok().body(value))
                .orElse(ResponseEntity.notFound().build());
    }

    // Добавить нового пользователя
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public User addUser(@Valid @RequestBody User user) {
        return userService.createUser(user);
    }

    // Обновить существующего пользователя
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable String id, @Valid @RequestBody User updatedUser) {
        try {
            return ResponseEntity.ok(userService.updateUser(id, updatedUser).get());
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());

        }
    }

    // Удалить пользователя
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable String id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    // Поиск пользователей по имени
    @GetMapping("/search-by-name/{name}")
    public List<User> searchByName(@PathVariable String name) {
        return userService.searchByName(name);
    }

    // Поиск пользователей по возрасту
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/search-by-age/{age}")
    public List<User> searchByAge(@PathVariable String age) {
        return userService.searchByAge(age);
    }

}
