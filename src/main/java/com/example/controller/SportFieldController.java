package com.example.controller;

import com.example.dto.request.SportFieldRequest;
import com.example.dto.response.SportFieldResponse;
import com.example.entity.SportField;
import com.example.mapper.SportFieldMapper;
import com.example.service.SportFieldService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sport-fields")
@RequiredArgsConstructor
public class SportFieldController {

    private final SportFieldService sportFieldService;
    private final SportFieldMapper sportFieldMapper;

    @PostMapping
    public ResponseEntity<SportFieldResponse> createSportField(@RequestBody @Valid SportFieldRequest sportFieldRequest) {
        SportField sportField = sportFieldService.createSportField(sportFieldMapper.toEntity(sportFieldRequest), sportFieldRequest.sportId());
        return ResponseEntity.status(HttpStatus.CREATED).body(sportFieldMapper.toResponse(sportField));
    }

    @GetMapping("{id}")
    public ResponseEntity<SportFieldResponse> getSportField(@PathVariable Long id) {
        return ResponseEntity.ok(sportFieldMapper.toResponse(sportFieldService.getSportFieldById(id)));
    }

    @GetMapping
    public ResponseEntity<List<SportFieldResponse>> getAllSportFieldsBySportId(@RequestParam(required = false) Long sportId) {
        List<SportField> allSportFields;
        if (sportId == null) {
            allSportFields = sportFieldService.getAllSportFields();
        } else {
            allSportFields = sportFieldService.getSportFieldsBySportId(sportId);
        }

        List<SportFieldResponse> result = allSportFields
                .stream()
                .map(sportFieldMapper::toResponse)
                .toList();
        return ResponseEntity.ok(result);
    }
}
