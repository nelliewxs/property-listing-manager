package com.example.demo.repository;

import com.example.demo.model.Agent;
import com.example.demo.model.Property;
import com.example.demo.model.PropertyStatus;
import com.example.demo.model.PropertyType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class JdbcPropertyRepository implements PropertyRepository {

    private static final String BASE_SELECT = """
            SELECT p.*, t.name AS type_name, a.full_name AS agent_name, a.phone AS agent_phone
            FROM property p
            JOIN property_type t ON p.type_id = t.id
            JOIN agent a ON p.agent_id = a.id
            """;

    private static final RowMapper<Property> MAPPER = (rs, i) -> {
        Property p = new Property();
        p.setId(rs.getLong("id"));
        p.setTitle(rs.getString("title"));
        p.setAddress(rs.getString("address"));
        p.setCity(rs.getString("city"));
        p.setPrice(rs.getBigDecimal("price"));
        p.setArea(rs.getDouble("area"));
        p.setRooms(rs.getInt("rooms"));
        p.setStatus(PropertyStatus.valueOf(rs.getString("status")));
        p.setType(new PropertyType(rs.getLong("type_id"), rs.getString("type_name")));
        p.setAgent(new Agent(rs.getLong("agent_id"), rs.getString("agent_name"), rs.getString("agent_phone")));
        return p;
    };

    private final JdbcTemplate jdbc;
    private final SimpleJdbcInsert insert;

    public JdbcPropertyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        this.insert = new SimpleJdbcInsert(jdbc)
                .withTableName("property")
                .usingGeneratedKeyColumns("id");
    }

    @Override
    public List<Property> findAll() {
        return jdbc.query(BASE_SELECT + " ORDER BY p.id", MAPPER);
    }

    @Override
    public List<Property> search(String city, Long typeId, BigDecimal maxPrice) {
        StringBuilder sql = new StringBuilder(BASE_SELECT).append(" WHERE 1=1");
        List<Object> args = new ArrayList<>();
        if (city != null) {
            sql.append(" AND LOWER(p.city) = LOWER(?)");
            args.add(city);
        }
        if (typeId != null) {
            sql.append(" AND p.type_id = ?");
            args.add(typeId);
        }
        if (maxPrice != null) {
            sql.append(" AND p.price <= ?");
            args.add(maxPrice);
        }
        sql.append(" ORDER BY p.id");
        return jdbc.query(sql.toString(), MAPPER, args.toArray());
    }

    @Override
    public List<Property> findFavoritesByCustomer(Long customerId) {
        return jdbc.query(BASE_SELECT
                + " JOIN favorite f ON f.property_id = p.id WHERE f.customer_id = ? ORDER BY p.id",
                MAPPER, customerId);
    }

    @Override
    public Optional<Property> findById(Long id) {
        return jdbc.query(BASE_SELECT + " WHERE p.id = ?", MAPPER, id).stream().findFirst();
    }

    @Override
    public Property save(Property p) {
        Number key = insert.executeAndReturnKey(Map.of(
                "title", p.getTitle(),
                "address", p.getAddress(),
                "city", p.getCity(),
                "price", p.getPrice(),
                "area", p.getArea(),
                "rooms", p.getRooms(),
                "status", p.getStatus().name(),
                "type_id", p.getType().getId(),
                "agent_id", p.getAgent().getId()));
        p.setId(key.longValue());
        return p;
    }

    @Override
    public void update(Property p) {
        jdbc.update("""
                UPDATE property SET title = ?, address = ?, city = ?, price = ?, area = ?, rooms = ?,
                status = ?, type_id = ?, agent_id = ? WHERE id = ?
                """,
                p.getTitle(), p.getAddress(), p.getCity(), p.getPrice(), p.getArea(), p.getRooms(),
                p.getStatus().name(), p.getType().getId(), p.getAgent().getId(), p.getId());
    }

    @Override
    public void deleteById(Long id) {
        jdbc.update("DELETE FROM favorite WHERE property_id = ?", id);
        jdbc.update("DELETE FROM viewing_request WHERE property_id = ?", id);
        jdbc.update("DELETE FROM property WHERE id = ?", id);
    }

    @Override
    public int countByType(Long typeId) {
        Integer c = jdbc.queryForObject("SELECT COUNT(*) FROM property WHERE type_id = ?", Integer.class, typeId);
        return c == null ? 0 : c;
    }

    @Override
    public int countByAgent(Long agentId) {
        Integer c = jdbc.queryForObject("SELECT COUNT(*) FROM property WHERE agent_id = ?", Integer.class, agentId);
        return c == null ? 0 : c;
    }
}
