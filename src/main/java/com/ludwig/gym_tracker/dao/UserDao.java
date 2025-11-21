package com.ludwig.gym_tracker.dao;

import com.ludwig.gym_tracker.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.Optional;

@Repository
public class UserDao {
    private final JdbcTemplate jdbc;

    public UserDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public int insertUser(String username, String passwordHash) {
        var sql = "insert into users(username,password) values(?,?)";
        var kh =  new GeneratedKeyHolder();

        jdbc.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, new String[]{"user_id"});
            ps.setString(1, username);
            ps.setString(2, passwordHash);
            return ps;
        }, kh);
        return ((Number) kh.getKey()).intValue();
    }

    public Optional<String> findPasswordHash(String username) {
        var sql = "select password from users where username = ?";
        return jdbc.query(sql, rs -> rs.next() ? Optional.of(rs.getString(1)) : Optional.empty(), username);
    }

    public Optional<User> findUserById(int id) {
        var sql = "select user_id, username, password from users where user_id = ?";

        return jdbc.query(sql, rs -> {
            if (rs.next()) {
                User u = new User();
                u.setUserId(rs.getInt("user_id"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                return Optional.of(u);
            }
            return Optional.empty();
        }, id);
    }
}
