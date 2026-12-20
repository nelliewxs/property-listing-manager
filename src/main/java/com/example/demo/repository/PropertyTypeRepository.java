package com.example.demo.repository;

import com.example.demo.model.PropertyType;

import java.util.List;
import java.util.Optional;

public interface PropertyTypeRepository {
    List<PropertyType> findAll();
    Optional<PropertyType> findById(Long id);
    PropertyType save(PropertyType type);
    void deleteById(Long id);
}
