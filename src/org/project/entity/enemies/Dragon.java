// ============================================================
// FILE: src/main/java/org/project/entity/enemies/Dragon.java
// ============================================================
package org.project.entity.enemies;

import org.project.entity.Entity;
import org.project.entity.players.Player;
import org.project.item.weapons.EnemyWeapon;
import org.project.util.Colors;

public class Dragon extends Enemy {

    public Dragon() {
        // Final boss: no XP reward since defeating it is the win condition, not a farmable kill.
        super(150, 0, new EnemyWeapon("Dragon Fangs", 25), "Dragon", 0);
    }

    @Override
    public void performAction(Entity target) {
        // Fire Breath ignores defending/armor entirely - it deals full raw damage no matter what.
        int damage = getWeapon().getDamage();
        System.out.println(Colors.RED + "\uD83D\uDD25 Dragon unleashes Fire Breath! Defense is useless!" + Colors.RESET);

        if (target instanceof Player) {
            ((Player) target).takeRawDamage(damage);
        } else {
            target.takeDamage(damage);
        }
    }
}
