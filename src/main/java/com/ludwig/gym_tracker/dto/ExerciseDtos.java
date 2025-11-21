package com.ludwig.gym_tracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ExerciseDtos {
    public record CreateExerciseRequest(
            @NotBlank String name,
            String description
    ) {}

    public record ExerciseResponse(int id, String name, String description) {}

    private ExerciseDtos() {}
}
