package org.mat.feature.card.def;

public class DrawnCard {
    private final Card card;
    private CardVisibility visibility;

    public DrawnCard(Card card, CardVisibility visibility) {
        this.card = card;
        this.visibility = visibility;
    }

    public Card getCard() {
        return card;
    }

    public CardVisibility getVisibility() {
        return visibility;
    }

    public void reveal() {
        this.visibility = CardVisibility.OPEN;
    }

    public boolean isHidden() {
        return this.visibility == CardVisibility.HIDDEN;
    }
}
