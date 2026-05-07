package com.example.cardsapi.controllers;

import com.example.cardsapi.models.Card;
import com.example.cardsapi.services.CardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@RestController // Tells Spring this handles web requests and returns JSON
@RequestMapping("/api/cards") // The base URL for all endpoints in this file
public class CardController {

    private final CardService cardService;

    @Autowired
    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    // --- 1. INSERT Method (POST) ---
    // Endpoint: POST http://localhost:8080/api/cards
    @PostMapping
    public ResponseEntity<Card> createCard(@RequestBody Card card) {
        Card savedCard = cardService.createCard(card);
        return ResponseEntity.ok(savedCard);
    }

    // --- 2. UPDATE Method (PUT) ---
    // Endpoint: PUT http://localhost:8080/api/cards/1
    @PutMapping("/{id}")
    public ResponseEntity<Card> updateCard(@PathVariable Long id, @RequestBody Card cardDetails) {
        Card updatedCard = cardService.updateCard(id, cardDetails);
        if (updatedCard != null) {
            return ResponseEntity.ok(updatedCard);
        }
        return ResponseEntity.notFound().build();
    }

    // --- 3. GET Method (Pagination) - Requirement #6 ---
    // Endpoint: GET http://localhost:8080/api/cards?page=0&size=10
    @GetMapping
    public ResponseEntity<Page<Card>> getAllCards(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        // PageRequest asks the database for a specific "chunk" of data
        PageRequest pageRequest = PageRequest.of(page, size);
        Page<Card> cards = cardService.getAllCards(pageRequest);
        return ResponseEntity.ok(cards);
    }

    // --- 4. 3rd Party API Call - Requirement #7 ---
    // Endpoint: GET http://localhost:8080/api/cards/verify-dummy
    @GetMapping("/verify-dummy")
    public ResponseEntity<String> callThirdPartyApi() {
        // We use RestTemplate to act as a client and call another API
        RestTemplate restTemplate = new RestTemplate();

        // Calling a public dummy API for demonstration
        String thirdPartyUrl = "https://jsonplaceholder.typicode.com/posts/1";

        // Fetch the response as a String
        String response = restTemplate.getForObject(thirdPartyUrl, String.class);

        return ResponseEntity.ok("Response from 3rd party: " + response);
    }
}