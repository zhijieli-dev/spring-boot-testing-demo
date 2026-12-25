package com.example.service;

import com.example.entity.Booking;
import com.example.entity.SportField;
import com.example.entity.User;
import com.example.enums.BookingStatus;
import com.example.enums.SportFieldStatus;
import com.example.exception.booking.BookingException;
import com.example.repository.BookingRepository;
import com.example.repository.SportFieldRepository;
import com.example.repository.SportRepository;
import com.example.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private UserService userService;

    @Mock
    private SportFieldService sportFieldService;

    @InjectMocks
    private BookingService bookingService;

    private User user;
    private SportField sportField;
    private LocalDateTime start;
    private LocalDateTime end;

    @BeforeEach
    void setUp() {
        user = new User();
        user.setId(1L);

        sportField = new SportField();
        sportField.setId(2L);
        sportField.setHourlyRate(new BigDecimal("30.00"));

        start = LocalDateTime.of(2030, 5, 10, 10, 0);
        end = start.plusMinutes(90);

        when(userService.getUserById(user.getId())).thenReturn(user);
        when(sportFieldService.getSportFieldById(sportField.getId())).thenReturn(sportField);
    }

    @Test
    void shouldCalculateCorrectTotalPrice() {
        when(bookingRepository.existsOverlappingBooking(sportField.getId(), start, end, BookingStatus.CONFIRMED)).thenReturn(false);
        when(bookingRepository.save(any(Booking.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Booking booking = bookingService.createBooking(user.getId(), sportField.getId(), start, end);

        assertThat(booking.getTotalPrice()).isEqualTo(new BigDecimal("45.00"));
    }

    @Test
    void shouldThrowExceptionWhenBookingOverlaps() {
        when(bookingRepository.existsOverlappingBooking(sportField.getId(), start, end, BookingStatus.CONFIRMED))
                .thenReturn(true);

        assertThatThrownBy(() -> bookingService.createBooking(user.getId(), sportField.getId(), start, end))
                .isInstanceOf(BookingException.class);

        verify(bookingRepository, never()).save(any(Booking.class));
    }

    @Test
    void shouldThrowExceptionWhenSportFieldIsUnderMaintenance() {
        sportField.setStatus(SportFieldStatus.MAINTENANCE);

        assertThatThrownBy(() -> bookingService.createBooking(user.getId(), sportField.getId(), start, end))
                .isInstanceOf(BookingException.class);

        verifyNoInteractions(bookingRepository);
    }
}