package com.example.mapper;

import com.example.dto.request.SportFieldRequest;
import com.example.dto.response.SportFieldResponse;
import com.example.entity.SportField;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SportFieldMapper {

    private final SportMapper sportMapper;

    public SportField toEntity(SportFieldRequest sportFieldRequest) {
        SportField sportField = new SportField();
        sportField.setName(sportFieldRequest.name());
        sportField.setHourlyRate(sportFieldRequest.hourlyRate());
        return sportField;
    }

    public SportFieldResponse toResponse(SportField sportField) {
        return new SportFieldResponse(
                sportField.getId(),
                sportField.getName(),
                sportField.getHourlyRate(),
                sportField.getStatus(),
                sportMapper.toResponse(sportField.getSport())
        );
    }

}
