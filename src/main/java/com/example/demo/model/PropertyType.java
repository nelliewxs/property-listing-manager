package com.example.demo.model;

import java.util.Objects;

public class PropertyType {
    private Long id;
    private String name;

    public PropertyType() {}

    public PropertyType(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PropertyType other)) return false;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() { return "PropertyType{id=" + id + ", name='" + name + "'}"; }
}
