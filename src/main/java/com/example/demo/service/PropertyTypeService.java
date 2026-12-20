package com.example.demo.service;

import com.example.demo.exception.InvalidDataException;
import com.example.demo.model.PropertyType;
import com.example.demo.repository.PropertyRepository;
import com.example.demo.repository.PropertyTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropertyTypeService {

    private final PropertyTypeRepository repo;
    private final PropertyRepository propertyRepo;

    public PropertyTypeService(PropertyTypeRepository repo, PropertyRepository propertyRepo) {
        this.repo = repo;
        this.propertyRepo = propertyRepo;
    }

    public List<PropertyType> findAll() {
        return repo.findAll();
    }

    public PropertyType create(String name) {
        if (name == null || name.isBlank()) {
            throw new InvalidDataException("Название типа обязательно");
        }
        return repo.save(new PropertyType(null, name.trim()));
    }

    public void delete(Long id) {
        if (propertyRepo.countByType(id) > 0) {
            throw new InvalidDataException("Нельзя удалить тип: к нему привязаны объекты");
        }
        repo.deleteById(id);
    }
}
