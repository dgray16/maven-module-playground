package com.example.persistence.model.entity;

import com.example.persistence.model.base.AbstractIdentifiable;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
public class User extends AbstractIdentifiable {

    private String name;

    private boolean active = true;

    @OneToMany(mappedBy = "user")
    private Set<Order> orders = new HashSet<>();

    public String getName() {
        return name;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public boolean isActive() {
        return active;
    }

    @Transient
    public Set<Order> getOrders() {
        return Collections.unmodifiableSet(orders);
    }

    @Override
    public String toString() {
        return String.format("User{id=%d}", getId());
    }
}
