package warhammer;

public class OrkBoy extends UnitBase{
    private int rage;        // 0-100
    private int waaagh;      // contador de gritos/energía

    public OrkBoy(String name, int hp, int rage) {
        super(name, "Orks", hp);
        this.rage = clamp(rage, 0, 100);
        this.waaagh = 0;
    }

    public int getRage() { return rage; }
    public int getWaaagh() { return waaagh; }

    public void getAngrier() {
        rage = clamp(rage + 15, 0, 100);
    }

    @Override
    public int attack() {
        // cuanto más rage, más pega
        return 8 + (rage / 20);
    }

    @Override
    public void battleCry() {
        waaagh++;
        System.out.println(getName() + ": WAAAGH!!! (" + waaagh + ")");
        getAngrier();
    }

    private int clamp(int v, int min, int max) {
        return Math.max(min, Math.min(max, v));
    }

    @Override
    public String toString() {
        return super.toString() + " OrkBoy{rage=" + rage + ", waaagh=" + waaagh + "}";
    }

}
