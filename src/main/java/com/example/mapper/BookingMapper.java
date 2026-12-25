package com.example.mapper;

import com.example.dto.request.BookingRequest;
import com.example.dto.response.BookingResponse;
import com.example.entity.Booking;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class BookingMapper {

    private final UserMapper userMapper;
    private final SportFieldMapper sportFieldMapper;

    public BookingResponse toResponse(Booking booking) {
        return  new BookingResponse(
                booking.getId(),
                booking.getStartTime(),
                booking.getEndTime(),
                booking.getTotalPrice(),
                booking.getStatus(),
                booking.getCreatedAt(),
                userMapper.toResponse(booking.getUser()),
                sportFieldMapper.toResponse(booking.getSportField())
        );
    }
}
