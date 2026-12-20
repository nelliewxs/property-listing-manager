package com.example.demo.repository;

import com.example.demo.model.PropertyType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class JdbcPropertyTypeRepository implements PropertyTypeRepository {

    private static final RowMapper<PropertyType> MAPPER =
            (rs, i) -> new PropertyType(rs.getLong("id"), rs.getString("name"));

    private final JdbcTemplate jdbc;
    private final SimpleJdbcInsert insert;

    public JdbcPropertyTypeRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        this.insert = new SimpleJdbcInsert(jdbc)
                .withTableName("property_type")
                .usingGeneratedKeyColumns("id");
    }

    @Override
    public List<PropertyType> findAll() {
        return jdbc.query("SELECT * FROM property_type ORDER BY id", MAPPER);
    }

    @Override
    public Optional<PropertyType> findById(Long id) {
        return jdbc.query("SELECT * FROM property_type WHERE id = ?", MAPPER, id).stream().findFirst();
    }

    @Override
    public PropertyType save(PropertyType type) {
        Number key = insert.executeAndReturnKey(Map.of("name", type.getName()));
        type.setId(key.longValue());
        return type;
    }

    @Override
    public void deleteById(Long id) {
        jdbc.update("DELETE FROM property_type WHERE id = ?", id);
    }
}
