package ru.Novoselov_Leonid.LocalChat.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.Novoselov_Leonid.LocalChat.entity.User;
import ru.Novoselov_Leonid.LocalChat.enums.UserStatus;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByLogin(String login);
    List<User> findByNickContainingIgnoreCase(String nickPart);
    List<User> findByStatus(UserStatus status);
}
