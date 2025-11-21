package com.ludwig.gym_tracker.controller;


import com.ludwig.gym_tracker.dto.CommonDtos.*;
import com.ludwig.gym_tracker.dto.ExerciseDtos.*;
import com.ludwig.gym_tracker.service.ExerciseService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/exercises")
public class ExerciseController {
    private final ExerciseService exerciseService;

    public ExerciseController(ExerciseService exerciseService) { this.exerciseService = exerciseService; }

    @PostMapping
    public ResponseEntity<IdResponse> createExercise(@Valid @RequestBody CreateExerciseRequest req) {
        int id = exerciseService.createExercise(req.name(), req.description());
        return ResponseEntity.created(URI.create("/api/exercises/" + id))
                .body(new IdResponse(id));
    }

    @GetMapping
    public List<ExerciseResponse> listExercises() {
        return exerciseService.listExercises().stream()
                .map(e -> new ExerciseResponse(e.getExerciseId(), e.getExerciseName(), e.getExerciseDescription()))
                .toList();
    }

    @GetMapping("/{id}")
    public ExerciseResponse getExercise(@PathVariable int id) {
        var e = exerciseService.getExerciseById(id);
        return new ExerciseResponse(e.getExerciseId(), e.getExerciseName(), e.getExerciseDescription());
    }
}
