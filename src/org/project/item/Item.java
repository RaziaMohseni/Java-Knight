// ============================================================
// FILE: src/main/java/org/project/item/Item.java
// ============================================================
package org.project.item;

import org.project.entity.Entity;

public interface Item {
    void use(Entity target);

    String getName();
}
