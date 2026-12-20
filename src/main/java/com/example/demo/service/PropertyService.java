package com.example.demo.service;

import com.example.demo.exception.InvalidDataException;
import com.example.demo.exception.PropertyNotFoundException;
import com.example.demo.model.Property;
import com.example.demo.model.PropertyStatus;
import com.example.demo.repository.AgentRepository;
import com.example.demo.repository.PropertyRepository;
import com.example.demo.repository.PropertyTypeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PropertyService {

    private final PropertyRepository repo;
    private final PropertyTypeRepository typeRepo;
    private final AgentRepository agentRepo;

    public PropertyService(PropertyRepository repo, PropertyTypeRepository typeRepo, AgentRepository agentRepo) {
        this.repo = repo;
        this.typeRepo = typeRepo;
        this.agentRepo = agentRepo;
    }

    public List<Property> findAll() {
        return repo.findAll();
    }

    public List<Property> search(String city, Long typeId, BigDecimal maxPrice) {
        if (maxPrice != null && maxPrice.signum() < 0) {
            throw new InvalidDataException("Максимальная цена не может быть отрицательной");
        }
        String c = (city == null || city.isBlank()) ? null : city.trim();
        return repo.search(c, typeId, maxPrice);
    }

    public Property getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new PropertyNotFoundException(id));
    }

    @Transactional
    public Property create(Property p) {
        validate(p);
        p.setStatus(PropertyStatus.AVAILABLE);
        return repo.save(p);
    }

    @Transactional
    public void update(Property p) {
        getById(p.getId());
        validate(p);
        repo.update(p);
    }

    @Transactional
    public void delete(Long id) {
        getById(id);
        repo.deleteById(id);
    }

    private void validate(Property p) {
        if (p.getTitle() == null || p.getTitle().isBlank())
            throw new InvalidDataException("Название обязательно");
        if (p.getCity() == null || p.getCity().isBlank())
            throw new InvalidDataException("Город обязателен");
        if (p.getAddress() == null || p.getAddress().isBlank())
            throw new InvalidDataException("Адрес обязателен");
        if (p.getPrice() == null || p.getPrice().signum() <= 0)
            throw new InvalidDataException("Цена должна быть больше 0");
        if (p.getArea() <= 0)
            throw new InvalidDataException("Площадь должна быть больше 0");
        if (p.getRooms() < 1)
            throw new InvalidDataException("Должна быть минимум 1 комната");
        if (p.getType() == null || typeRepo.findById(p.getType().getId()).isEmpty())
            throw new InvalidDataException("Тип недвижимости не найден");
        if (p.getAgent() == null || agentRepo.findById(p.getAgent().getId()).isEmpty())
            throw new InvalidDataException("Агент не найден");
    }
}
