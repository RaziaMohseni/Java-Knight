// ============================================================
// FILE: src/main/java/org/project/entity/players/ICombatActions.java
// ============================================================
package org.project.entity.players;

import org.project.entity.Entity;

public interface ICombatActions {
    void lightAttack(Entity target);

    void heavyAttack(Entity target);

    void defend();

    void heal();

    void specialAbility(Entity target);
}
