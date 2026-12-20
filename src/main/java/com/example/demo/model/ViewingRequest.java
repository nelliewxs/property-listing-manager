package com.example.demo.model;

import java.time.LocalDate;
import java.util.Objects;

public class ViewingRequest {
    private Long id;
    private Customer customer;     // N:1
    private Property property;     // N:1
    private LocalDate preferredDate;
    private RequestStatus status;

    public ViewingRequest() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Property getProperty() { return property; }
    public void setProperty(Property property) { this.property = property; }
    public LocalDate getPreferredDate() { return preferredDate; }
    public void setPreferredDate(LocalDate preferredDate) { this.preferredDate = preferredDate; }
    public RequestStatus getStatus() { return status; }
    public void setStatus(RequestStatus status) { this.status = status; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ViewingRequest other)) return false;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() {
        return "ViewingRequest{id=" + id + ", date=" + preferredDate + ", status=" + status + "}";
    }
}
