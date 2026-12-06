package com.example;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
@RestController
public class VulnerableController {

    private final JdbcTemplate jdbc;

    public VulnerableController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }


    // 1: SQL Injection
    @GetMapping("/users/search")
    public List<Map<String, Object>> searchByName(@RequestParam String name) {
        String sql = "SELECT * FROM users WHERE name = '" + name + "'";
        return jdbc.queryForList(sql);
    }



    // 2: hardcoded secret
    private static final String API_KEY = "sk-1234567890abcdef";

    // 3: lack of authorization
    @DeleteMapping("/admin/users/{id}")
    public void deleteUser(@PathVariable Long id) {
    }
}