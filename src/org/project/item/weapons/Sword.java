// ============================================================
// FILE: src/main/java/org/project/item/weapons/Sword.java
// ============================================================
package org.project.item.weapons;

import org.project.entity.Entity;

import java.util.List;

public class Sword extends Weapon {

    private int abilityCharge;

    public Sword() {
        super("Sword", 12, 0);
        this.abilityCharge = 0;
    }

    @Override
    public void use(Entity target) {
        target.takeDamage(getDamage());
    }

    @Override
    public String getDescription() {
        return "A reliable steel sword. Deals " + getDamage() + " damage per strike.";
    }

    // BONUS: unique ability that hits multiple targets and builds charge
    public void uniqueAbility(List<Entity> targets) {
        abilityCharge += 2;
        for (Entity target : targets) {
            target.takeDamage(getDamage());
        }
    }

    public int getAbilityCharge() {
        return abilityCharge;
    }
}
