/**
 * Abstract base class for the two healing-potion types. Both potions share the
 * same automatic-consume behaviour and differ only in how much HP they restore,
 * which is a textbook case for inheritance.
 */
public abstract class Potion extends GameObject implements Collectible {

    private final String name;
    private final int healAmount;

    protected Potion(char symbol, String name, int healAmount) {
        super(symbol);
        this.name = name;
        this.healAmount = healAmount;
    }

    public String getName() {
        return name;
    }

    public int getHealAmount() {
        return healAmount;
    }

    /**
     * Potions are consumed automatically. If the hero is already at full HP the
     * potion is NOT consumed and stays in the room (returns false).
     */
    @Override
    public boolean collect(Hero hero) {
        if (hero.getHp() >= hero.getMaxHp()) {
            return false; // full HP: leave the potion where it is
        }
        hero.heal(healAmount);
        return true; // consumed: remove from room
    }
}
