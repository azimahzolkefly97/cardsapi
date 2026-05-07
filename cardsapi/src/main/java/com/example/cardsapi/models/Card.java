package com.example.cardsapi.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "cards") // This will create a table named 'cards' in your MSSQL database
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "card_number", nullable = false, unique = true)
    private String cardNumber;

    @Column(name = "card_type", nullable = false)
    private String cardType; // e.g., CREDIT, DEBIT

    @Column(name = "status", nullable = false)
    private String status; // e.g., ACTIVE, INACTIVE

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // --- Constructors ---
    public Card() {
        this.createdAt = LocalDateTime.now();
    }

    // --- Getters and Setters ---
    // These allow other parts of the application to read and modify the data

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getCardType() {
        return cardType;
    }

    public void setCardType(String cardType) {
        this.cardType = cardType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}