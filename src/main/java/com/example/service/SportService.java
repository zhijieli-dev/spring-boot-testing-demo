package com.example.service;

import com.example.entity.Sport;
import com.example.exception.sport.SportException;
import com.example.exception.sport.SportExceptionEnum;
import com.example.repository.SportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SportService {

    private final SportRepository sportRepository;

    public Sport createSport(Sport sport) {
        if (sportRepository.existsByName(sport.getName())) {
            throw new SportException(SportExceptionEnum.SPORT_ALREADY_EXISTS);
        }
        return sportRepository.save(sport);
    }

    public Sport getSportById(Long id) throws RuntimeException {
        return sportRepository.findById(id)
                .orElseThrow(() -> new SportException(SportExceptionEnum.SPORT_NOT_FOUND));
    }

    public List<Sport> getAllSports() {
        return sportRepository.findAll();
    }
}
