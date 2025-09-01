package ru.netology.dz_nosql.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    private String id;

    // Для предотвращения внесения некорректных данных применим аннотации @NotBlank, @Email, @Pattern
    @NotBlank(message = "Имя обязательно")
    private String name;

    @Email(message = "Неверный адрес электронной почты")
    private String email;

    @Pattern(regexp = "\\d+", message = "Возраст должен содержать цифры")
    private String age;

}
