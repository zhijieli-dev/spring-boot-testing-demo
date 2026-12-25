package com.example.controller;

import com.example.dto.request.BookingRequest;
import com.example.dto.response.BookingResponse;
import com.example.entity.Booking;
import com.example.exception.booking.BookingException;
import com.example.exception.booking.BookingExceptionEnum;
import com.example.mapper.BookingMapper;
import com.example.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;
    private final BookingMapper bookingMapper;

    @PostMapping
    public ResponseEntity<BookingResponse> createBooking(@RequestBody @Valid BookingRequest bookingRequest) {
        Booking booking = bookingService.createBooking(bookingRequest.userId(), bookingRequest.sportFieldId(), bookingRequest.startTime(), bookingRequest.endTime());
        return ResponseEntity.status(HttpStatus.CREATED).body(bookingMapper.toResponse(booking));
    }

    @GetMapping("{id}")
    public ResponseEntity<BookingResponse> getBooking(@PathVariable Long id){
        return ResponseEntity.ok(bookingMapper.toResponse(bookingService.getBookingById(id)));
    }

    @GetMapping
    public ResponseEntity<List<BookingResponse>> getBookings(
            @RequestParam(value = "userId", required = false) Long userId,
            @RequestParam(value = "sportFieldId", required = false) Long sportFieldId
    ){
        if ((userId == null && sportFieldId == null) || (userId != null && sportFieldId != null)) {
            throw new BookingException(BookingExceptionEnum.BOOKING_INVALID_BOOKING_FILTER);
        }

        List<Booking> list;

        if(userId != null) {
            list = bookingService.getBookingsByUserId(userId);
        }
        else {
            list = bookingService.getBookingsBySportFieldId(sportFieldId);
        }

        List<BookingResponse> result = list.stream()
                .map(bookingMapper::toResponse)
                .toList();

        return ResponseEntity.ok(result);
    }

    @PatchMapping("{id}/cancel")
    public ResponseEntity<Void> cancelBooking(@PathVariable Long id){
        bookingService.cancelBooking(id);
        return ResponseEntity.noContent().build();
    }

}
