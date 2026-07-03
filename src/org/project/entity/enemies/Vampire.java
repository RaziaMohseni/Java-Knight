// ============================================================
// FILE: src/main/java/org/project/entity/enemies/Vampire.java
// ============================================================
package org.project.entity.enemies;

import org.project.entity.Entity;
import org.project.item.weapons.EnemyWeapon;
import org.project.util.Colors;

public class Vampire extends org.project.entity.enemies.Enemy {

    public Vampire() {
        super(35, 0, new EnemyWeapon("Vampiric Claws", 9), "Vampire", 25);
    }

    @Override
    public void performAction(Entity target) {
        int damage = getWeapon().getDamage();
        System.out.println("\uD83E\uDD87  Vampire attacks " + target.getName() + " for " + damage + " damage!");
        target.takeDamage(damage);

        // Heals itself for 30% of the damage it just dealt.
        int lifesteal = (int) Math.round(damage * 0.30);
        heal(lifesteal);
        System.out.println(Colors.GREEN + "\uD83E\uDD87 Vampire drains life! Healed for " + lifesteal + " HP." + Colors.RESET);
    }
}
