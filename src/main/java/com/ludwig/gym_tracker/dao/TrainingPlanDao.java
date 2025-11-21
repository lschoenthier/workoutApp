package com.ludwig.gym_tracker.dao;

import com.ludwig.gym_tracker.model.TrainingPlan;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;
import java.util.Optional;

@Repository
public class TrainingPlanDao {
    private final JdbcTemplate jdbc;

    public TrainingPlanDao(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    public int insertTrainingPlan(String planName, String planDescription, int userId) {
        var sql = "insert into training_plans(training_plan_name,training_plan_description,user_id) values(?,?,?)";
        var kh = new GeneratedKeyHolder();

        jdbc.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, new String[]{"training_plan_id"});
            ps.setString(1, planName);
            ps.setString(2, planDescription);
            ps.setInt(3, userId);
            return ps;
        }, kh);
        return ((Number) kh.getKey()).intValue();
    }

    public List<TrainingPlan> findTrainingPlans(int userId) {
        var sql = "select training_plan_id,training_plan_name,training_plan_description from training_plans where user_id=?";

        return jdbc.query(sql, (rs, i) -> {
            TrainingPlan tp = new TrainingPlan();
            tp.setPlanId(rs.getInt("training_plan_id"));
            tp.setPlanName(rs.getString("training_plan_name"));
            tp.setPlanDescription(rs.getString("training_plan_description"));
            tp.setUserId(userId);
            return tp;
        }, userId);
    }

    public Optional<TrainingPlan> findTrainingPlanById(int planId) {

    }
}
