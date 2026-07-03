// ============================================================
// FILE: src/main/java/org/project/item/weapons/Staff.java
// ============================================================
package org.project.item.weapons;

import org.project.entity.Entity;

public class Staff extends Weapon {

    public Staff() {
        super("Staff", 8, 0);
    }

    @Override
    public void use(Entity target) {
        target.takeDamage(getDamage());
    }

    @Override
    public String getDescription() {
        return "An enchanted staff humming with arcane energy. Deals " + getDamage() + " damage per strike.";
    }
}
