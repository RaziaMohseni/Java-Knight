// ============================================================
// FILE: src/main/java/org/project/entity/enemies/Enemy.java
// ============================================================
package org.project.entity.enemies;

import org.project.entity.Entity;
import org.project.item.weapons.Weapon;

public abstract class Enemy implements Entity {
    private int hp;
    private int maxHP;
    private int mp;
    private Weapon weapon;
    private String name;
    private int xpReward;
    private boolean isStunned;

    public Enemy(int hp, int mp, Weapon weapon, String name, int xpReward) {
        this.hp = hp;
        this.maxHP = hp;
        this.mp = mp;
        this.weapon = weapon;
        this.name = name;
        this.xpReward = xpReward;
        this.isStunned = false;
    }

    @Override
    public void attack(Entity target) {
        target.takeDamage(weapon.getDamage());
    }

    @Override
    public void defend() {
        // Base enemies do not have a defend stance by default.
    }

    @Override
    public void heal(int health) {
        hp += health;
        if (hp > maxHP) {
            hp = maxHP;
        }
    }

    @Override
    public void fillMana(int mana) {
        mp += mana;
    }

    @Override
    public void takeDamage(int damage) {
        hp -= damage;
        if (hp < 0) {
            hp = 0;
        }
    }

    // Overload: optionally ignore armor/defense reductions entirely (e.g. Dragon's Fire Breath logic
    // is handled on the Player side, but this overload exists so Enemy also supports raw damage).
    public void takeDamage(int damage, boolean ignoreArmor) {
        // For enemies there is no armor layer, so both versions behave the same way,
        // but the overload is required to satisfy the assignment's overloading requirement.
        takeDamage(damage);
    }

    @Override
    public int getMaxHP() {
        return maxHP;
    }

    @Override
    public int getMaxMP() {
        return mp;
    }

    @Override
    public boolean isAlive() {
        return hp > 0;
    }

    @Override
    public int getHp() {
        return hp;
    }

    @Override
    public int getMp() {
        return mp;
    }

    @Override
    public String getName() {
        return name;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public int getXpReward() {
        return xpReward;
    }

    public boolean isStunned() {
        return isStunned;
    }

    public void setStunned(boolean stunned) {
        this.isStunned = stunned;
    }

    // Each enemy subclass defines its own turn behaviour (Goblin's crit, Skeleton's resurrection,
    // Vampire's lifesteal, Dragon's fire breath). This is where polymorphism kicks in during combat.
    public abstract void performAction(Entity target);
}
