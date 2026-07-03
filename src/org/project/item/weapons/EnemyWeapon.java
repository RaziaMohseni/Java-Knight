// ============================================================
// FILE: src/main/java/org/project/item/weapons/EnemyWeapon.java
// ============================================================
package org.project.item.weapons;

import org.project.entity.Entity;

// A generic concrete weapon used by enemy subclasses (Goblin, Skeleton, Vampire, Dragon),
// since Weapon is abstract and every enemy still needs something to swing.
public class EnemyWeapon extends Weapon {

    public EnemyWeapon(String name, int damage) {
        super(name, damage, 0);
    }

    @Override
    public void use(Entity target) {
        target.takeDamage(getDamage());
    }

    @Override
    public String getDescription() {
        return getName() + " deals " + getDamage() + " damage.";
    }
}
