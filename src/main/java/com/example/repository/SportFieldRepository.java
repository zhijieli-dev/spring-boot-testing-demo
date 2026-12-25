package com.example.repository;

import com.example.entity.SportField;
import com.example.enums.SportFieldStatus;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SportFieldRepository extends JpaRepository<SportField, Long> {
    Optional<SportField> findByName(String name);
    boolean existsByName(String name);
    List<SportField> findAllByStatus(SportFieldStatus status);
    List<SportField> findAllBySport_IdAndStatus(Long sportId, SportFieldStatus status);

    @Override
    @EntityGraph(attributePaths = "sport")
    Optional<SportField> findById(Long id);

    @Override
    @EntityGraph(attributePaths = "sport")
    List<SportField> findAll();

    @EntityGraph(attributePaths = "sport")
    List<SportField> findAllBySport_Id(Long sportId);
}
