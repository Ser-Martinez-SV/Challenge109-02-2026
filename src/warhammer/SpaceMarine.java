package warhammer;

public class SpaceMarine extends UnitBase{
    private String chapter;
    private int armor;

    public SpaceMarine(String name, int hp, String chapter, int armor) {
        super(name, "Imperium", hp);
        this.chapter = chapter;
        this.armor = clamp(armor, 0, 100);
    }
    public String getChapter() { return chapter; }
    public int getArmor() { return armor; }

    public void setArmor(int armor) {
        this.armor = clamp(armor, 0, 100);
    }

    // Método propio (no está en la interfaz)
    public void bolterBurst() {
        System.out.println(getName() + " dispara una ráfaga de bólter!");
    }

    @Override
    public int attack() {
        // daño base + pequeño bonus por armadura alta (ejemplo simple)
        return 12 + (armor >= 70 ? 3 : 0);
    }

    @Override
    public void battleCry() {
        System.out.println(getName() + " (" + chapter + "): For the Emperor!");
    }

    private int clamp(int v, int min, int max) {
        return Math.max(min, Math.min(max, v));
    }

    @Override
    public String toString() {
        return super.toString() + " SpaceMarine{chapter='" + chapter + "', armor=" + armor + "}";
    }

}
