package model;

public class Stats {
    private int baseStr;
    private int baseCon;
    private int finalStr;
    private int finalCon;

    public Stats(int baseStr, int baseCon, int bonusStr, int bonusCon) {
        this.baseStr = baseStr;
        this.baseCon = baseCon;
        this.finalStr = baseStr + bonusStr;
        this.finalCon = baseCon + bonusCon;
    }

    public int getFinalStr() { return finalStr; }
    public int getFinalCon() { return finalCon; }
}
