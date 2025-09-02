package org.example.userservice2025.models;

import jakarta.persistence.Entity;

@Entity(name = "roles")
public class Role extends BaseModel{
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}