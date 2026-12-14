package org.mat.feature.card.def;

public enum Suit {
    SPADES("♠", "<:spades_lined:1048984378694447105>"),
    HEARTS("♥", ":hearts:"),
    DIAMONDS("♦", ":diamonds:"),
    CLUBS("♣", "<:clubs_lined:1048984376995762286>");

    private final String rawShape, discordEmoji;

    Suit(String rawShape, String discordEmoji) {
        this.rawShape = rawShape;
        this.discordEmoji = discordEmoji;
    }

    public String getRawShape() {
        return rawShape;
    }

    public String getDiscordEmoji() {
        return discordEmoji;
    }

    @Override
    public String toString() {
        return rawShape;
    }
}
