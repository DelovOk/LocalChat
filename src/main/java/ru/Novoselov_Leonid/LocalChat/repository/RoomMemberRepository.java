package ru.Novoselov_Leonid.LocalChat.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.Novoselov_Leonid.LocalChat.entity.RoomMember;

import java.util.List;
import java.util.Optional;

public interface RoomMemberRepository extends JpaRepository<RoomMember, Long> {
    List<RoomMember> findByUserId(Long userId);
    Optional<RoomMember> findByRoomIdAndUserId(Long roomId, Long userId);
    List<RoomMember> findByRoomIdAndIsBannedFalse(Long roomId);
    List<RoomMember> findByRoomIdAndIsBannedTrue(Long roomId);
    List<RoomMember> findByRoomId(Long roomId);
    void deleteByRoomId(Long roomId);
    @Query("SELECT rm FROM RoomMember rm JOIN FETCH rm.room " +
            "WHERE rm.user.id = :userId AND rm.isBanned = false " +
            "ORDER BY rm.room.updatedAt DESC")
    List<RoomMember> findActiveMembershipsByUserId(@Param("userId") Long userId);
}
