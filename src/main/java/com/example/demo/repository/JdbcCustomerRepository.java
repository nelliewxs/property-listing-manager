package com.example.demo.repository;

import com.example.demo.model.Customer;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JdbcCustomerRepository implements CustomerRepository {

    private static final RowMapper<Customer> MAPPER =
            (rs, i) -> new Customer(rs.getLong("id"), rs.getString("name"), rs.getString("email"));

    private final JdbcTemplate jdbc;

    public JdbcCustomerRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Customer> findAll() {
        return jdbc.query("SELECT * FROM customer ORDER BY id", MAPPER);
    }

    @Override
    public Optional<Customer> findById(Long id) {
        return jdbc.query("SELECT * FROM customer WHERE id = ?", MAPPER, id).stream().findFirst();
    }
}
