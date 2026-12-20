package com.example.demo.repository;

import com.example.demo.model.Property;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface PropertyRepository {
    List<Property> findAll();
    List<Property> search(String city, Long typeId, BigDecimal maxPrice);
    List<Property> findFavoritesByCustomer(Long customerId);
    Optional<Property> findById(Long id);
    Property save(Property property);
    void update(Property property);
    void deleteById(Long id);
    int countByType(Long typeId);
    int countByAgent(Long agentId);
}
