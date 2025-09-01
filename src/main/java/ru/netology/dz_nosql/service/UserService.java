package ru.netology.dz_nosql.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.netology.dz_nosql.model.User;
import ru.netology.dz_nosql.repozitory.UserRepository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;

    // Получение всех пользователей
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Создание нового пользователя
    public User createUser(User user) {
        return userRepository.save(user);
    }

    // Обновление существующего пользователя
    public Optional<User> updateUser(String id, User updatedUser) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("Пользователь с таким ID не найден");
        }
        updatedUser.setId(id); // Устанавливаем новый ID
        return Optional.ofNullable(userRepository.save(updatedUser));
    }

    // Удаление пользователя
    public void deleteUser(String id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("Пользователь с таким ID не найден");
        }
        userRepository.deleteById(id);
    }

    // Поиск пользователей по имени
    public List<User> searchByName(String name) {
        return userRepository.findByName(name);
    }

    // Поиск пользователей по возрасту
    public List<User> searchByAge(String age) {
        return userRepository.findByAge(age);
    }

    // Получение пользователя по ID
    public Optional<User> getUserById(String id) {
        return userRepository.findById(id);
    }

}

