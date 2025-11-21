package com.ludwig.gym_tracker.dao;

import com.ludwig.gym_tracker.model.Exercise;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;
import java.util.Optional;

@Repository
public class ExerciseDao {
    private final JdbcTemplate jdbc;

    public ExerciseDao(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    public int insertExercise(String exerciseName, String exerciseDescription) {
        var sql = "insert into exercises(exercise_name,exercise_description) values(?,?)";
        var kh = new GeneratedKeyHolder();

        jdbc.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, new String[]{"exercise_id"});
            ps.setString(1, exerciseName);
            ps.setString(2, exerciseDescription);
            return ps;
        }, kh);
        return ((Number) kh.getKey()).intValue();
    }

    public List<Exercise> findExercises() {
        var sql = "select exercise_id,exercise_name,exercise_description from exercises order by exercise_name";

        return jdbc.query(sql, (rs, i) -> {
            Exercise e = new Exercise();
            e.setExerciseId(rs.getInt("exercise_id"));
            e.setExerciseName(rs.getString("exercise_name"));
            e.setExerciseDescription(rs.getString("exercise_description"));
            return e;
        });
    }

    public Optional<Exercise> findExerciseById(int exerciseId) {
        var sql = "select exercise_id,exercise_name,exercise_description from exercises where exercise_id=?";

        return jdbc.query(sql, rs -> {
            if (rs.next()) {
                Exercise e = new Exercise();
                e.setExerciseId(rs.getInt("exercise_id"));
                e.setExerciseName(rs.getString("exercise_name"));
                e.setExerciseDescription(rs.getString("exercise_description"));
                return Optional.of(e);
            }
            return Optional.empty();
        }, exerciseId);
    }
}
