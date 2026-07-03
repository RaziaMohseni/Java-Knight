// ============================================================
// FILE: src/main/java/org/project/item/consumables/Flask.java
// ============================================================
package org.project.item.consumables;

import org.project.entity.Entity;

public class Flask extends org.project.item.consumables.Consumable {

    public Flask() {
        super("Health Flask", 3);
    }

    @Override
    public void use(Entity target) {
        if (getQuantity() <= 0) {
            return;
        }
        target.heal(target.getMaxHP() / 10);
        consumeOne();
    }

    @Override
    public String getDescription() {
        return "A small flask of restorative liquid. Heals 10% of max HP when consumed.";
    }
}
