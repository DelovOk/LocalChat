package ru.Novoselov_Leonid.LocalChat.dto.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "Введите логин")
        @Size(min = 3, max = 30, message = "Логин должен содержать не менее 3 символов")
        String login,

        @NotBlank(message = "Введите пароль")
        @Size(min = 6, max = 50, message = "Пароль должен содержать не менее 6 символов")
        String password,

        @NotBlank(message = "Введите никнейм")
        @Size(min = 3, max = 30, message = "Никнейм должен содержать не менее 3 символа")
        String nick
) {}
