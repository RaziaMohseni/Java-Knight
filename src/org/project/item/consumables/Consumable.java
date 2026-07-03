// ============================================================
// FILE: src/main/java/org/project/item/consumables/Consumable.java
// ============================================================
package org.project.item.consumables;

import org.project.item.Item;

public abstract class Consumable implements Item {
    private String name;
    private int quantity;

    public Consumable(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    @Override
    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    protected void consumeOne() {
        if (quantity > 0) {
            quantity--;
        }
    }

    public abstract String getDescription();
}
