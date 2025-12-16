package model.race;

import model.StatBonuses;

public class HalfOrcRace implements RaceInterface {

    @Override
    public String getName() {
        return "Half-Orc";
    }

    @Override
    public void talk() {
        System.out.println("Half-Orc: *Грубий рик* 'Кров та честь!'");
    }

    @Override
    public StatBonuses getBonuses() {
        return new StatBonuses(1, 2);
    }
}
