package com.example.service;

import com.example.entity.Booking;
import com.example.entity.SportField;
import com.example.entity.User;
import com.example.enums.BookingStatus;
import com.example.enums.SportFieldStatus;
import com.example.exception.booking.BookingException;
import com.example.exception.booking.BookingExceptionEnum;
import com.example.repository.BookingRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserService userService;
    private final SportFieldService sportFieldService;

    @Transactional
    public Booking createBooking(Long userId, Long sportFieldId, LocalDateTime startTime, LocalDateTime endTime) {
        User user = userService.getUserById(userId);
        SportField sportField = sportFieldService.getSportFieldById(sportFieldId);

        if (sportField.getStatus() != SportFieldStatus.ACTIVE) {
            throw new BookingException(BookingExceptionEnum.BOOKING_FIELD_STATUS_NOT_CORRECT);
        }

        if (!endTime.isAfter(startTime)) {
            throw new BookingException(BookingExceptionEnum.BOOKING_VALUE_NOT_CORRECT);
        }

        if (bookingRepository.existsOverlappingBooking(sportFieldId, startTime, endTime, BookingStatus.CONFIRMED)) {
            throw new BookingException(BookingExceptionEnum.BOOKING_ALREADY_EXISTS);
        }

        long minutes = Duration.between(startTime, endTime).toMinutes();
        BigDecimal totalPrice = sportField.getHourlyRate()
                .multiply(BigDecimal.valueOf(minutes))
                .divide(BigDecimal.valueOf(60), 2, RoundingMode.HALF_UP);

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setSportField(sportField);
        booking.setStartTime(startTime);
        booking.setEndTime(endTime);
        booking.setStatus(BookingStatus.CONFIRMED);
        booking.setTotalPrice(totalPrice);

        return bookingRepository.save(booking);
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new BookingException(BookingExceptionEnum.BOOKING_NOT_FOUND));
    }

    public List<Booking> getBookingsByUserId(Long userId) {
        return bookingRepository.findAllByUser_Id(userId);
    }

    public List<Booking> getBookingsBySportFieldId(Long sportFieldId) {
        return bookingRepository.findAllBySportField_Id(sportFieldId);
    }

    @Transactional
    public void cancelBooking(Long id) {
        Booking booking = getBookingById(id);
        if(booking.getStatus() == BookingStatus.CANCELLED) {
            return;
        }
        booking.setStatus(BookingStatus.CANCELLED);
    }
}
