// ============================================================
// FILE: src/main/java/org/project/item/weapons/Dagger.java
// ============================================================
package org.project.item.weapons;

import org.project.entity.Entity;

public class Dagger extends Weapon {

    public Dagger() {
        super("Dagger", 10, 0);
    }

    @Override
    public void use(Entity target) {
        target.takeDamage(getDamage());
    }

    @Override
    public String getDescription() {
        return "A razor-sharp dagger built for quick, precise strikes. Deals " + getDamage() + " damage per strike.";
    }
}
