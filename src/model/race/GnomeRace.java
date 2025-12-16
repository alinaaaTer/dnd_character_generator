package model.race;

import model.StatBonuses;

public class GnomeRace implements RaceInterface {

    @Override
    public String getName() {
        return "Forest Gnome";
    }

    @Override
    public void talk() {
        System.out.println("Gnome: *Скрипучий голос* 'За ліси та печери!'");
    }

    @Override
    public StatBonuses getBonuses() {
        return new StatBonuses(1, 2);
    }
}
