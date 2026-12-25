package com.example.controller;

import com.example.dto.request.SportRequest;
import com.example.dto.response.SportResponse;
import com.example.entity.Sport;
import com.example.mapper.SportMapper;
import com.example.service.SportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sports")
@RequiredArgsConstructor
public class SportController {

    private final SportService sportService;
    private final SportMapper sportMapper;

    @PostMapping
    public ResponseEntity<SportResponse> save(@RequestBody @Valid SportRequest sportRequest) {
        Sport sport = sportService.createSport(sportMapper.toEntity(sportRequest));
        return ResponseEntity.status(HttpStatus.CREATED).body(sportMapper.toResponse(sport));
    }

    @GetMapping("{id}")
    public ResponseEntity<SportResponse> getSportById(@PathVariable Long id) {
        return ResponseEntity.ok(sportMapper.toResponse(sportService.getSportById(id)));
    }

    @GetMapping
    public ResponseEntity<List<SportResponse>> getAllSports() {
        List<SportResponse> result = sportService.getAllSports()
                .stream()
                .map(sportMapper::toResponse)
                .toList();
        return ResponseEntity.ok(result);
    }
}
