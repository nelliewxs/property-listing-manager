package com.example.demo.repository;

import com.example.demo.model.Customer;
import com.example.demo.model.Property;
import com.example.demo.model.RequestStatus;
import com.example.demo.model.ViewingRequest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class JdbcViewingRequestRepository implements ViewingRequestRepository {

    private static final String BASE_SELECT = """
            SELECT vr.*, p.title AS property_title, c.name AS customer_name
            FROM viewing_request vr
            JOIN property p ON vr.property_id = p.id
            JOIN customer c ON vr.customer_id = c.id
            """;

    private static final RowMapper<ViewingRequest> MAPPER = (rs, i) -> {
        ViewingRequest r = new ViewingRequest();
        r.setId(rs.getLong("id"));
        Customer c = new Customer();
        c.setId(rs.getLong("customer_id"));
        c.setName(rs.getString("customer_name"));
        r.setCustomer(c);
        Property p = new Property();
        p.setId(rs.getLong("property_id"));
        p.setTitle(rs.getString("property_title"));
        r.setProperty(p);
        r.setPreferredDate(rs.getDate("preferred_date").toLocalDate());
        r.setStatus(RequestStatus.valueOf(rs.getString("status")));
        return r;
    };

    private final JdbcTemplate jdbc;
    private final SimpleJdbcInsert insert;

    public JdbcViewingRequestRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        this.insert = new SimpleJdbcInsert(jdbc)
                .withTableName("viewing_request")
                .usingGeneratedKeyColumns("id");
    }

    @Override
    public List<ViewingRequest> findAll() {
        return jdbc.query(BASE_SELECT + " ORDER BY vr.id DESC", MAPPER);
    }

    @Override
    public List<ViewingRequest> findByCustomer(Long customerId) {
        return jdbc.query(BASE_SELECT + " WHERE vr.customer_id = ? ORDER BY vr.id DESC", MAPPER, customerId);
    }

    @Override
    public Optional<ViewingRequest> findById(Long id) {
        return jdbc.query(BASE_SELECT + " WHERE vr.id = ?", MAPPER, id).stream().findFirst();
    }

    @Override
    public ViewingRequest save(ViewingRequest r) {
        Number key = insert.executeAndReturnKey(Map.of(
                "customer_id", r.getCustomer().getId(),
                "property_id", r.getProperty().getId(),
                "preferred_date", java.sql.Date.valueOf(r.getPreferredDate()),
                "status", r.getStatus().name()));
        r.setId(key.longValue());
        return r;
    }

    @Override
    public void updateStatus(Long id, RequestStatus status) {
        jdbc.update("UPDATE viewing_request SET status = ? WHERE id = ?", status.name(), id);
    }
}
