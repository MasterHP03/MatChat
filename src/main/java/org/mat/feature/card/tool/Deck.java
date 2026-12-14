package org.mat.feature.card.tool;

import org.mat.feature.card.def.Card;
import org.mat.feature.card.def.Rank;
import org.mat.feature.card.def.Suit;

import java.util.*;

public class Deck {

    private final List<Card> cards = new ArrayList<Card>();
    private final Random random;

    public Deck() {
        this(new Random());
    }

    public Deck(Random random) {
        this.random = random;
        reset();
    }

    /**
     * Fill deck and shuffle (basic 52 cards)
     */
    public void reset() {
        cards.clear();
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                cards.add(new Card(suit, rank));
            }
        }
        shuffle();
    }

    /**
     * Shuffle deck randomly (Fisher-Yates)
     */
    public void shuffle() {
        Collections.shuffle(cards, random);
    }

    public Card draw() {
        if (isEmpty()) {
            throw new NoSuchElementException("No cards in this deck");
        }
        return cards.removeLast();
    }

    public List<Card> draw(int count) {
        if (count > cards.size()) {
            throw new IllegalArgumentException("The amount " + count + " is larger than remaining deck size " + cards.size());
        }
        List<Card> drawn = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            drawn.add(draw());
        }
        return drawn;
    }

    public int remainingCount() {
        return cards.size();
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }

}
