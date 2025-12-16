package model;

public class StatBonuses {
    public final int constitutionBonus;
    public final int strengthBonus;

    public StatBonuses(int con, int str) {
        this.constitutionBonus = con;
        this.strengthBonus = str;
    }

    @Override
    public String toString() {
        return "CON: +" + constitutionBonus + ", STR: +" + strengthBonus;
    }
}
