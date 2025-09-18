package ru.netology.dz_nosql.controller;

import jakarta.annotation.security.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.dz_nosql.model.User;
import ru.netology.dz_nosql.service.UserService;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    // Получить список всех пользователей
    @PreAuthorize("hasAnyRole('ROLE_WRITE', 'ROLE_DELETE')")
    @GetMapping("/")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // Найти пользователя по ID
    @Secured("ROLE_READ")
    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable String id) {
        Optional<User> user = userService.getUserById(id);
        return user.map(value -> ResponseEntity.ok().body(value))
                .orElse(ResponseEntity.notFound().build());
    }

    // Поиск пользователей по имени
    @GetMapping("/search-by-name/{name}")
    public List<User> searchByName(@PathVariable String name) {
        return userService.searchByName(name);
    }

    // Поиск пользователей по имени
    @PreAuthorize("#username == authentication.principal.username")
    @GetMapping("/auth")
    public String authUser (String username) {
        return "Auth" + username;
    }

    // Поиск пользователей по возрасту
    @RolesAllowed("ROLE_WRITE")
    @GetMapping("/search-by-age/{age}")
    public List<User> searchByAge(@PathVariable String age) {
        return userService.searchByAge(age);
    }

}
