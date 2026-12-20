package com.example.demo.service;

import com.example.demo.exception.InvalidDataException;
import com.example.demo.exception.PropertyNotAvailableException;
import com.example.demo.exception.PropertyNotFoundException;
import com.example.demo.model.Customer;
import com.example.demo.model.Property;
import com.example.demo.model.PropertyStatus;
import com.example.demo.model.RequestStatus;
import com.example.demo.model.ViewingRequest;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.PropertyRepository;
import com.example.demo.repository.ViewingRequestRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class ViewingRequestService {

    private final ViewingRequestRepository repo;
    private final PropertyRepository propertyRepo;
    private final CustomerRepository customerRepo;

    public ViewingRequestService(ViewingRequestRepository repo,
                                 PropertyRepository propertyRepo,
                                 CustomerRepository customerRepo) {
        this.repo = repo;
        this.propertyRepo = propertyRepo;
        this.customerRepo = customerRepo;
    }

    public List<ViewingRequest> findAll() {
        return repo.findAll();
    }

    public List<ViewingRequest> findByCustomer(Long customerId) {
        return repo.findByCustomer(customerId);
    }

    @Transactional
    public ViewingRequest create(Long customerId, Long propertyId, LocalDate date) {
        Customer customer = customerRepo.findById(customerId)
                .orElseThrow(() -> new InvalidDataException("Клиент не найден"));
        Property property = propertyRepo.findById(propertyId)
                .orElseThrow(() -> new PropertyNotFoundException(propertyId));

        // бизнес-правила
        if (property.getStatus() != PropertyStatus.AVAILABLE) {
            throw new PropertyNotAvailableException("Объект недоступен для просмотра: " + property.getTitle());
        }
        if (date == null || date.isBefore(LocalDate.now())) {
            throw new InvalidDataException("Дата просмотра не может быть в прошлом");
        }

        ViewingRequest request = new ViewingRequest();
        request.setCustomer(customer);
        request.setProperty(property);
        request.setPreferredDate(date);
        request.setStatus(RequestStatus.PENDING);
        return repo.save(request);
    }

    @Transactional
    public void approve(Long requestId) {
        ViewingRequest request = getPendingRequest(requestId);
        Property property = propertyRepo.findById(request.getProperty().getId())
                .orElseThrow(() -> new PropertyNotFoundException(request.getProperty().getId()));
        if (property.getStatus() != PropertyStatus.AVAILABLE) {
            throw new PropertyNotAvailableException("Объект уже не доступен: " + property.getTitle());
        }
        property.setStatus(PropertyStatus.RESERVED);   // при одобрении объект резервируется
        propertyRepo.update(property);
        repo.updateStatus(requestId, RequestStatus.APPROVED);
    }

    @Transactional
    public void reject(Long requestId) {
        getPendingRequest(requestId);
        repo.updateStatus(requestId, RequestStatus.REJECTED);
    }

    private ViewingRequest getPendingRequest(Long id) {
        ViewingRequest request = repo.findById(id)
                .orElseThrow(() -> new InvalidDataException("Заявка не найдена: " + id));
        if (request.getStatus() != RequestStatus.PENDING) {
            throw new InvalidDataException("Заявка уже обработана");
        }
        return request;
    }
}
