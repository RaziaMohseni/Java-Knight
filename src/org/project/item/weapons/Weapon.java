// ============================================================
// FILE: src/main/java/org/project/item/weapons/Weapon.java
// ============================================================
package org.project.item.weapons;

import org.project.entity.Entity;
import org.project.item.Item;

public abstract class Weapon implements Item {
    private int damage;
    private int manaCost;
    private String name;

    public Weapon(String name, int damage, int manaCost) {
        this.name = name;
        this.damage = damage;
        this.manaCost = manaCost;
    }

    @Override
    public void use(Entity target) {
        target.takeDamage(damage);
    }

    @Override
    public String getName() {
        return name;
    }

    public int getDamage() {
        return damage;
    }

    public int getManaCost() {
        return manaCost;
    }

    public abstract String getDescription();
}
