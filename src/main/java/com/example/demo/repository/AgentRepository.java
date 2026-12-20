package com.example.demo.repository;

import com.example.demo.model.Agent;

import java.util.List;
import java.util.Optional;

public interface AgentRepository {
    List<Agent> findAll();
    Optional<Agent> findById(Long id);
    Agent save(Agent agent);
    void deleteById(Long id);
}
