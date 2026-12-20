package com.example.demo.repository;

import com.example.demo.model.RequestStatus;
import com.example.demo.model.ViewingRequest;

import java.util.List;
import java.util.Optional;

public interface ViewingRequestRepository {
    List<ViewingRequest> findAll();
    List<ViewingRequest> findByCustomer(Long customerId);
    Optional<ViewingRequest> findById(Long id);
    ViewingRequest save(ViewingRequest request);
    void updateStatus(Long id, RequestStatus status);
}
