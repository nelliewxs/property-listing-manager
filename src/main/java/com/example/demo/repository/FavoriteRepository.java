package com.example.demo.repository;

public interface FavoriteRepository {
    void add(Long customerId, Long propertyId);
    void remove(Long customerId, Long propertyId);
    boolean exists(Long customerId, Long propertyId);
}
