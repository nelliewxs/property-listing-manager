package com.example.demo.service;

import com.example.demo.exception.PropertyNotFoundException;
import com.example.demo.model.Property;
import com.example.demo.repository.FavoriteRepository;
import com.example.demo.repository.PropertyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FavoriteService {

    private final FavoriteRepository favoriteRepo;
    private final PropertyRepository propertyRepo;

    public FavoriteService(FavoriteRepository favoriteRepo, PropertyRepository propertyRepo) {
        this.favoriteRepo = favoriteRepo;
        this.propertyRepo = propertyRepo;
    }

    public void add(Long customerId, Long propertyId) {
        propertyRepo.findById(propertyId).orElseThrow(() -> new PropertyNotFoundException(propertyId));
        if (!favoriteRepo.exists(customerId, propertyId)) {
            favoriteRepo.add(customerId, propertyId);
        }
    }

    public void remove(Long customerId, Long propertyId) {
        favoriteRepo.remove(customerId, propertyId);
    }

    public List<Property> findByCustomer(Long customerId) {
        return propertyRepo.findFavoritesByCustomer(customerId);
    }
}
