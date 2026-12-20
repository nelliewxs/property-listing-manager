package com.example.demo.repository;

import com.example.demo.model.Agent;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class JdbcAgentRepository implements AgentRepository {

    private static final RowMapper<Agent> MAPPER =
            (rs, i) -> new Agent(rs.getLong("id"), rs.getString("full_name"), rs.getString("phone"));

    private final JdbcTemplate jdbc;
    private final SimpleJdbcInsert insert;

    public JdbcAgentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        this.insert = new SimpleJdbcInsert(jdbc)
                .withTableName("agent")
                .usingGeneratedKeyColumns("id");
    }

    @Override
    public List<Agent> findAll() {
        return jdbc.query("SELECT * FROM agent ORDER BY id", MAPPER);
    }

    @Override
    public Optional<Agent> findById(Long id) {
        return jdbc.query("SELECT * FROM agent WHERE id = ?", MAPPER, id).stream().findFirst();
    }

    @Override
    public Agent save(Agent agent) {
        Number key = insert.executeAndReturnKey(
                Map.of("full_name", agent.getFullName(), "phone", agent.getPhone()));
        agent.setId(key.longValue());
        return agent;
    }

    @Override
    public void deleteById(Long id) {
        jdbc.update("DELETE FROM agent WHERE id = ?", id);
    }
}
