package ru.Novoselov_Leonid.LocalChat.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.Novoselov_Leonid.LocalChat.entity.File;

import java.util.List;

public interface FileRepository extends JpaRepository<File, Long> {
    List<File> findByMessageId(Long messageId);
}
