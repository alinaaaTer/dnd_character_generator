package model;

public class CharacterMemento {
    private final Stats stats;

    public CharacterMemento(Stats stats) {
        this.stats = stats;
    }

    public Stats getSavedStats() {
        return stats;
    }
}
