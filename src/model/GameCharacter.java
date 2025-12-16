package model;

import model.race.RaceInterface;

public class GameCharacter {
    private String name;
    private String clazz;
    private RaceInterface race;
    private Stats stats;

    public GameCharacter(String name, String clazz, RaceInterface race, Stats stats) {
        this.name = name;
        this.clazz = clazz;
        this.race = race;
        this.stats = stats;
    }

    public String getName() { return name; }
    public String getClazz() { return clazz; }
    public RaceInterface getRace() { return race; }
    public Stats getStats() { return stats; }

    public void setStats(Stats stats) { this.stats = stats; }

    @Override
    public String toString() {
        return name + " | " + race.getName() + " | " + clazz +
                " | STR=" + stats.getFinalStr() +
                " CON=" + stats.getFinalCon();
    }
}
