package com.example.demo.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class JdbcFavoriteRepository implements FavoriteRepository {

    private final JdbcTemplate jdbc;

    public JdbcFavoriteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public void add(Long customerId, Long propertyId) {
        jdbc.update("INSERT INTO favorite(customer_id, property_id) VALUES (?, ?)", customerId, propertyId);
    }

    @Override
    public void remove(Long customerId, Long propertyId) {
        jdbc.update("DELETE FROM favorite WHERE customer_id = ? AND property_id = ?", customerId, propertyId);
    }

    @Override
    public boolean exists(Long customerId, Long propertyId) {
        Integer count = jdbc.queryForObject(
                "SELECT COUNT(*) FROM favorite WHERE customer_id = ? AND property_id = ?",
                Integer.class, customerId, propertyId);
        return count != null && count > 0;
    }
}
