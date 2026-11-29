package ru.Novoselov_Leonid.LocalChat.dto.auth;

public record AuthResponse(
        String token,
        Long userId,
        String login,
        String nick,
        String role
) {}
