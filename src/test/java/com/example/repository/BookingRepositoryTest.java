package com.example.repository;

import com.example.config.Config;
import com.example.entity.Booking;
import com.example.entity.Sport;
import com.example.entity.SportField;
import com.example.entity.User;
import com.example.enums.BookingStatus;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.Month;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(Config.class)
@RequiredArgsConstructor
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
public class BookingRepositoryTest {
    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final SportRepository sportRepository;
    private final SportFieldRepository sportFieldRepository;

    private User user;
    private SportField sportField;
    private Booking booking;

    @BeforeEach
    void setUp() {
        String suffix = UUID.randomUUID().toString();

        Sport sport = new Sport();
        sport.setName("Sport-" + suffix);
        sport = sportRepository.save(sport);

        user = new User();
        user.setName("Mario");
        user.setEmail("Mario-" + suffix + "@gmail.com");
        userRepository.save(user);

        sportField = new SportField();
        sportField.setSport(sport);
        sportField.setName("Campo-" + suffix);
        sportField.setHourlyRate(new BigDecimal("30.00"));
        sportFieldRepository.save(sportField);

        booking = new Booking();
        booking.setUser(user);
        booking.setSportField(sportField);
        booking.setTotalPrice(new BigDecimal("60.00"));
        booking.setStartTime(LocalDateTime.of(2020, Month.JANUARY, 1, 10, 0, 0));
        booking.setEndTime(LocalDateTime.of(2020, Month.JANUARY, 1, 12, 0, 0));
        bookingRepository.save(booking);
    }

    @Test
    void shouldReturnTrueWhenBookingOverlaps() {
        // Given
        LocalDateTime startTime = LocalDateTime.of(2020, Month.JANUARY, 1, 11, 0, 0);
        LocalDateTime endTime = LocalDateTime.of(2020, Month.JANUARY, 1, 13, 0, 0);

        // When
        boolean result = bookingRepository.existsOverlappingBooking(sportField.getId(), startTime, endTime, BookingStatus.CONFIRMED);

        // Then
        assertThat(result).isTrue();
    }

    @Test
    void shouldReturnFalseWhenBookingsAreAdjacent() {
        // Given
        LocalDateTime startTime = LocalDateTime.of(2020, Month.JANUARY, 1, 12, 0, 0);
        LocalDateTime endTime = LocalDateTime.of(2020, Month.JANUARY, 1, 14, 0, 0);

        // When
        boolean result = bookingRepository.existsOverlappingBooking(sportField.getId(), startTime, endTime, BookingStatus.CONFIRMED);

        // Then
        assertThat(result).isFalse();
    }

    @Test
    void shouldReturnFalseWhenBookingIsCancelled() {
        // Given
        booking.setStatus(BookingStatus.CANCELLED);
        LocalDateTime startTime = LocalDateTime.of(2020, Month.JANUARY, 1, 11, 0, 0);
        LocalDateTime endTime = LocalDateTime.of(2020, Month.JANUARY, 1, 13, 0, 0);

        // When
        boolean result = bookingRepository.existsOverlappingBooking(sportField.getId(), startTime, endTime, BookingStatus.CONFIRMED);

        // Then
        assertThat(result).isFalse();
    }
}
