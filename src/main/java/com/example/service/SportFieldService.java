package com.example.service;

import com.example.entity.Sport;
import com.example.entity.SportField;
import com.example.exception.field.SportFieldException;
import com.example.exception.field.SportFieldExceptionEnum;
import com.example.repository.SportFieldRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SportFieldService {

    private final SportFieldRepository sportFieldRepository;
    private final SportService sportService;

    @Transactional
    public SportField createSportField(SportField sportField, Long sportId) {
        if (sportFieldRepository.existsByName(sportField.getName())) {
            throw new SportFieldException(SportFieldExceptionEnum.SPORT_FIELD_NAME_ALREADY_EXISTS);
        }
        if (sportField.getHourlyRate() == null || sportField.getHourlyRate().compareTo(BigDecimal.ZERO) <= 0) {
            throw new SportFieldException(SportFieldExceptionEnum.SPORT_FIELD_VALUE_NOT_CORRECT);
        }

        Sport sport = sportService.getSportById(sportId);

        sportField.setSport(sport);

        return sportFieldRepository.save(sportField);
    }

    public SportField getSportFieldById(Long id) {
        return sportFieldRepository.findById(id)
                .orElseThrow(() -> new SportFieldException(SportFieldExceptionEnum.SPORT_FIELD_NOT_FOUND));
    }

    public List<SportField> getAllSportFields() {
        return sportFieldRepository.findAll();
    }

    public List<SportField> getSportFieldsBySportId(Long sportId) {
        return sportFieldRepository.findAllBySport_Id(sportId);
    }
}
