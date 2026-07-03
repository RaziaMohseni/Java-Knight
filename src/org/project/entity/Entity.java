// ============================================================
// FILE: src/main/java/org/project/entity/Entity.java
// ============================================================
package org.project.entity;

public interface Entity {
    void attack(Entity target);

    void defend();

    void heal(int health);

    void fillMana(int mana);

    void takeDamage(int damage);

    int getMaxHP();

    int getMaxMP();

    boolean isAlive();

    int getHp();

    int getMp();

    String getName();
}
