package com.example.cardsapi.services;

import com.example.cardsapi.models.Card;
import com.example.cardsapi.repositories.CardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class CardService {

    // This brings in the repository we created earlier so we can use its database methods
    private final CardRepository cardRepository;

    @Autowired
    public CardService(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    // --- INSERT Method ---
    // @Transactional ensures that if something goes wrong halfway through saving,
    // the database rolls back the changes so you don't get corrupted data.
    @Transactional
    public Card createCard(Card card) {
        return cardRepository.save(card);
    }

    // --- UPDATE Method ---
    @Transactional
    public Card updateCard(Long id, Card cardDetails) {
        // First, we check if the card actually exists in the database
        Optional<Card> optionalCard = cardRepository.findById(id);

        if (optionalCard.isPresent()) {
            Card existingCard = optionalCard.get();
            // Update the fields with the new details
            existingCard.setCardNumber(cardDetails.getCardNumber());
            existingCard.setCardType(cardDetails.getCardType());
            existingCard.setStatus(cardDetails.getStatus());

            // Save the updated card back to the database
            return cardRepository.save(existingCard);
        }
        return null; // If the card isn't found, we return null
    }

    // --- GET Method (Single Card) ---
    // readOnly = true makes the query slightly faster because Spring knows
    // we aren't going to change any data.
    @Transactional(readOnly = true)
    public Optional<Card> getCardById(Long id) {
        return cardRepository.findById(id);
    }

    // --- GET Method (Pagination) ---
    // This directly supports requirement #6 for your paginated API!
    @Transactional(readOnly = true)
    public Page<Card> getAllCards(Pageable pageable) {
        return cardRepository.findAll(pageable);
    }
}