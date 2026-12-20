package com.example.demo.service;

import com.example.demo.exception.InvalidDataException;
import com.example.demo.model.Agent;
import com.example.demo.repository.AgentRepository;
import com.example.demo.repository.PropertyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgentService {

    private final AgentRepository repo;
    private final PropertyRepository propertyRepo;

    public AgentService(AgentRepository repo, PropertyRepository propertyRepo) {
        this.repo = repo;
        this.propertyRepo = propertyRepo;
    }

    public List<Agent> findAll() {
        return repo.findAll();
    }

    public Agent create(String fullName, String phone) {
        if (fullName == null || fullName.isBlank()) {
            throw new InvalidDataException("Имя агента обязательно");
        }
        if (phone == null || phone.isBlank()) {
            throw new InvalidDataException("Телефон агента обязателен");
        }
        return repo.save(new Agent(null, fullName.trim(), phone.trim()));
    }

    public void delete(Long id) {
        if (propertyRepo.countByAgent(id) > 0) {
            throw new InvalidDataException("Нельзя удалить агента: за ним закреплены объекты");
        }
        repo.deleteById(id);
    }
}
