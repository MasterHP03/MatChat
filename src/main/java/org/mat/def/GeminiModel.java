package org.mat.def;

public enum GeminiModel {
    HELIUM("gemini-helium"),
    HYDRO("gemini-4-hydrogen"),
    FLASH38("gemini-3.8-flash"),
    FLASH36("gemini-3.6-flash"),
    FLASHLITE35("gemini-3.5-flash-lite");

    private final String id;

    GeminiModel(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    /**
     * Converts user-input command into the enum.
     */
    public static GeminiModel from(String text) {
        for (GeminiModel s : values()) {
            if (s.name().equalsIgnoreCase(text) || s.id.equalsIgnoreCase(text)) {
                return s;
            }
        }
        return null;
    }
}
