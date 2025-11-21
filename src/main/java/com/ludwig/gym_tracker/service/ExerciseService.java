package com.ludwig.gym_tracker.service;

import com.ludwig.gym_tracker.dao.ExerciseDao;
import com.ludwig.gym_tracker.model.Exercise;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExerciseService {
    private final ExerciseDao exerciseDao;
    public ExerciseService(ExerciseDao exerciseDao) { this.exerciseDao = exerciseDao; }

    public int createExercise(String exerciseName, String exerciseDescription) {
        String cleanName = exerciseName.trim();
        String cleanDescription = (exerciseDescription == null || exerciseDescription.isBlank()) ? null : exerciseDescription.trim();

        try {
            return exerciseDao.insertExercise(cleanName, cleanDescription);
        } catch (DuplicateKeyException e) {
            throw new IllegalArgumentException("Exercise name already exists");
        }
    }

    public List<Exercise> listExercises() {
        return exerciseDao.findExercises();
    }

    public Exercise getExerciseById(int exerciseId) {
        return exerciseDao.findExerciseById(exerciseId)
                .orElseThrow(() -> new IllegalArgumentException("Exercise not found"));
    }
}
