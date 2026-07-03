// ============================================================
// FILE: src/main/java/org/project/item/armors/LeatherArmor.java
// ============================================================
package org.project.item.armors;

public class LeatherArmor extends org.project.item.armors.Armor {

    public LeatherArmor() {
        super("Leather Armor", 3, 18);
    }

    @Override
    public String getDescription() {
        return "Flexible leather armor that favors mobility over raw protection. Reduces incoming damage by " + getDefense() + ".";
    }
}
