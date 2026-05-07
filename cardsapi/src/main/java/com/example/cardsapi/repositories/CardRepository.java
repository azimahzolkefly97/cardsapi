package com.example.cardsapi.repositories;

import com.example.cardsapi.models.Card;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CardRepository extends JpaRepository<Card, Long> {
    // By extending JpaRepository, Spring Boot automatically gives us methods like:
    // save(), findAll(), findById(), deleteById()
    // We don't have to write any code for these basic database operations!
}