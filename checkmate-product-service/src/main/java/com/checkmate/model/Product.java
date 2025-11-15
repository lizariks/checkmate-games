package com.checkmate.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class Product extends PanacheEntity {
    public String name;
    public double price;
    public long stock;
    public long minPlayers;
    public long maxPlayers;

    public Product() {
    }

    public Product(String name, double price, long stock, long minPlayers, long maxPlayers) {
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.minPlayers = minPlayers;
        this.maxPlayers = maxPlayers;
    }
}
