package com.example.repository;

import com.example.entity.Booking;
import com.example.entity.User;
import com.example.enums.BookingStatus;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    @EntityGraph(attributePaths = {"user", "sportField.sport"})
    List<Booking> findAllByUser_Id(Long userId);

    @EntityGraph(attributePaths = {"user", "sportField.sport"})
    List<Booking> findAllBySportField_Id(Long sportFieldId);

    List<Booking> findAllByStatus(BookingStatus status);

    List<Booking> findAllByUser_IdAndStatus(Long id, BookingStatus status);
    List<Booking> findAllBySportField_IdAndStatus(Long id, BookingStatus status);

    List<Booking> findAllByUserOrderByStartTimeAsc(User user);
    List<Booking> findAllByStartTimeBetween(LocalDateTime start, LocalDateTime end);

    @Query("""
        SELECT CASE WHEN COUNT(b) > 0 THEN true ELSE false END
        FROM Booking b
        WHERE b.sportField.id = :sportFieldId
        AND b.status = :status
        AND b.startTime < :endTime
        AND b.endTime > :startTime
    """)
    boolean existsOverlappingBooking(
            @Param("sportFieldId") Long sportFieldId,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime,
            @Param("status") BookingStatus status);

    @Override
    @EntityGraph(attributePaths = {"user", "sportField.sport"})
    Optional<Booking> findById(Long aLong);
}
