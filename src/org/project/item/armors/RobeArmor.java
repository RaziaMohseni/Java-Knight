// ============================================================
// FILE: src/main/java/org/project/item/armors/RobeArmor.java
// ============================================================
package org.project.item.armors;

public class RobeArmor extends org.project.item.armors.Armor {

    public RobeArmor() {
        super("Robe Armor", 2, 15);
    }

    @Override
    public String getDescription() {
        return "A light enchanted robe woven with protective runes. Reduces incoming damage by " + getDefense() + ".";
    }
}
