// ============================================================
// FILE: src/main/java/org/project/entity/enemies/Goblin.java
// ============================================================
package org.project.entity.enemies;

import org.project.entity.Entity;
import org.project.item.weapons.EnemyWeapon;
import org.project.util.Colors;

import java.util.Random;

public class Goblin extends org.project.entity.enemies.Enemy {

    private static final Random RANDOM = new Random();

    public Goblin() {
        super(30, 0, new EnemyWeapon("Rusty Dagger", 8), "Goblin", 20);
    }

    @Override
    public void performAction(Entity target) {
        // 30% chance each turn to use Critical Strike (2x damage)
        if (RANDOM.nextInt(100) < 30) {
            int critDamage = getWeapon().getDamage() * 2;
            System.out.println(Colors.RED + "\uD83D\uDC79 Goblin used Critical Strike!" + Colors.RESET);
            target.takeDamage(critDamage);
        } else {
            System.out.println("\uD83D\uDC79  Goblin attacks " + target.getName() + " for " + getWeapon().getDamage() + " damage!");
            target.takeDamage(getWeapon().getDamage());
        }
    }
}
