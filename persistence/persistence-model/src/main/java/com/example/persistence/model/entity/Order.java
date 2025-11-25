package com.example.persistence.model.entity;

import com.example.persistence.model.base.AbstractIdentifiable;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "orders")
public class Order extends AbstractIdentifiable {

    private UUID partNumber = UUID.randomUUID();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private User user;

    public UUID getPartNumber() {
        return partNumber;
    }

    public User getUser() {
        return user;
    }

    public void setUser(final User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return String.format("Order{id=%d}", getId());
    }
}
