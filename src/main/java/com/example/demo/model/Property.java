package com.example.demo.model;

import java.math.BigDecimal;
import java.util.Objects;

public class Property {
    private Long id;
    private String title;
    private String address;
    private String city;
    private BigDecimal price;
    private double area;
    private int rooms;
    private PropertyStatus status;
    private PropertyType type;   // N:1
    private Agent agent;         // N:1

    public Property() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public double getArea() { return area; }
    public void setArea(double area) { this.area = area; }
    public int getRooms() { return rooms; }
    public void setRooms(int rooms) { this.rooms = rooms; }
    public PropertyStatus getStatus() { return status; }
    public void setStatus(PropertyStatus status) { this.status = status; }
    public PropertyType getType() { return type; }
    public void setType(PropertyType type) { this.type = type; }
    public Agent getAgent() { return agent; }
    public void setAgent(Agent agent) { this.agent = agent; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Property other)) return false;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() {
        return "Property{id=" + id + ", title='" + title + "', city='" + city + "', price=" + price + "}";
    }
}
