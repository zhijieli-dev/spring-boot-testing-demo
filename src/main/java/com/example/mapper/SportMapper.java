package com.example.mapper;

import com.example.dto.request.SportRequest;
import com.example.dto.response.SportResponse;
import com.example.entity.Sport;
import org.springframework.stereotype.Component;

@Component
public class SportMapper {

    public Sport toEntity(SportRequest request) {
        Sport sport = new Sport();
        sport.setName(request.name());
        return sport;
    }

    public SportResponse toResponse(Sport sport) {
        return new SportResponse(sport.getId(), sport.getName());
    }
}
