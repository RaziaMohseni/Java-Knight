// ============================================================
// FILE: src/main/java/org/project/entity/enemies/Skeleton.java
// ============================================================
package org.project.entity.enemies;

import org.project.entity.Entity;
import org.project.item.weapons.EnemyWeapon;
import org.project.util.Colors;

public class Skeleton extends org.project.entity.enemies.Enemy {

    private boolean hasResurrected;

    public Skeleton() {
        super(40, 0, new EnemyWeapon("Bone Sword", 10), "Skeleton", 30);
        this.hasResurrected = false;
    }

    @Override
    public void performAction(Entity target) {
        System.out.println("\u2620\uFE0F  Skeleton attacks " + target.getName() + " for " + getWeapon().getDamage() + " damage!");
        target.takeDamage(getWeapon().getDamage());
    }

    // Called from the combat loop right after the Skeleton would normally die.
    // The first time its HP hits 0, it rises again with half its max HP instead of dying.
    public boolean tryResurrect() {
        if (!isAlive() && !hasResurrected) {
            hasResurrected = true;
            int reviveHP = getMaxHP() / 2;
            heal(reviveHP);
            System.out.println(Colors.YELLOW + "\u2620\uFE0F The Skeleton rises again with " + reviveHP + " HP!" + Colors.RESET);
            return true;
        }
        return false;
    }

    public boolean hasResurrected() {
        return hasResurrected;
    }
}
