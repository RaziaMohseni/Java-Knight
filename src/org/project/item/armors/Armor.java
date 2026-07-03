// ============================================================
// FILE: src/main/java/org/project/item/armors/Armor.java
// ============================================================
package org.project.item.armors;

import org.project.entity.Entity;
import org.project.item.Item;

public abstract class Armor implements Item {
    private int defense;
    private int maxDefense;
    private int durability;
    private int maxDurability;
    private boolean isBroke;
    private String name;

    public Armor(String name, int defense, int durability) {
        this.name = name;
        this.defense = defense;
        this.maxDefense = defense;
        this.durability = durability;
        this.maxDurability = durability;
        this.isBroke = false;
    }

    @Override
    public void use(Entity target) {
        // Armor is equipped, not "used" on a target. No-op by default.
    }

    @Override
    public String getName() {
        return name;
    }

    public void checkBreak() {
        if (durability <= 0) {
            isBroke = true;
            defense = 0;
        }
    }

    // BONUS: repair restores the armor back to its original max values
    public void repair() {
        isBroke = false;
        defense = maxDefense;
        durability = maxDurability;
    }

    public int getDefense() {
        return defense;
    }

    public int getMaxDefense() {
        return maxDefense;
    }

    public int getDurability() {
        return durability;
    }

    public int getMaxDurability() {
        return maxDurability;
    }

    public boolean isBroke() {
        return isBroke;
    }

    // Called whenever this armor absorbs a hit; wears it down over time.
    protected void reduceDurability(int amount) {
        durability -= amount;
        if (durability < 0) {
            durability = 0;
        }
        checkBreak();
    }

    public abstract String getDescription();
}
