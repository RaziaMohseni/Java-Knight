// ============================================================
// FILE: src/main/java/org/project/item/armors/KnightArmor.java
// ============================================================
package org.project.item.armors;

public class KnightArmor extends org.project.item.armors.Armor {

    public KnightArmor() {
        super("Knight Armor", 5, 20);
    }

    @Override
    public String getDescription() {
        return "Heavy plate armor forged for frontline knights. Reduces incoming damage by " + getDefense() + ".";
    }
}
