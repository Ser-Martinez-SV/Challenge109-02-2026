package warhammer;
import java.util.Objects;
public abstract class UnitBase implements Combatant{
    private String name;
    private String faction;
    private int hp;

    public UnitBase(String name, String faction, int hp) {
        this.name = name;
        this.faction = faction;
        this.hp = Math.max(0, hp);
    }

    public String getName() { return name; }
    public String getFaction() { return faction; }
    public int getHp() { return hp; }

    public void setHp(int hp) {
        this.hp = Math.max(0, hp);
    }

    // Método común a todos: recibir daño
    public void receiveDamage(int dmg) {
        if (dmg < 0) dmg = 0;
        setHp(this.hp - dmg);
    }

    @Override
    public boolean isAlive() {
        return hp > 0;
    }

    // Igualdad base: mismo nombre + facción (puedes ajustar)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UnitBase)) return false;
        UnitBase unitBase = (UnitBase) o;
        return Objects.equals(name, unitBase.name) &&
                Objects.equals(faction, unitBase.faction);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, faction);
    }

    @Override
    public String toString() {
        return "Unit{" +
                "name='" + name + '\'' +
                ", faction='" + faction + '\'' +
                ", hp=" + hp +
                '}';
    }

    // OJO: attack() y battleCry() NO están implementados aquí:
    // obligamos a las hijas a definirlos (por eso abstract + implements)
    @Override
    public abstract int attack();

    @Override
    public abstract void battleCry();
}


