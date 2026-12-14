package org.mat.feature.card.def;

public record Card(Suit suit, Rank rank) implements Comparable<Card> {

    public String toPromptText() {
        return rank.getSymbol() + suit.getRawShape();
    }

    public String toDiscordText() {
        return rank.getSymbol() + suit.getDiscordEmoji();
    }

    @Override
    public int compareTo(Card other) {
        // Rank-wise -> Suit-ordinal
        int rankCompare = Integer.compare(this.rank.getValue(), other.rank.getValue());
        if (rankCompare != 0) {
            return rankCompare;
        }
        return this.suit.compareTo(other.suit);
    }

    @Override
    public String toString() {
        return toPromptText();
    }

}
