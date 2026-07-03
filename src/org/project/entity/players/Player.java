// ============================================================
// FILE: src/main/java/org/project/entity/players/Player.java
// ============================================================
package org.project.entity.players;

import org.project.entity.Entity;
import org.project.item.armors.Armor;
import org.project.item.weapons.Weapon;
import org.project.util.Colors;

public abstract class Player implements Entity {
    private String name;
    private int hp;
    private int maxHP;
    private int mp;
    private int maxMP;
    private Weapon weapon;
    private Armor armor;
    private int xp;
    private int level;
    private boolean isDefending;
    private boolean isInvisible;
    private boolean nextAttackCritical;

    private static final int XP_PER_LEVEL = 100;

    public Player(String name, int maxHP, int maxMP, Weapon weapon, Armor armor) {
        this.name = name;
        this.maxHP = maxHP;
        this.hp = maxHP;
        this.maxMP = maxMP;
        this.mp = maxMP;
        this.weapon = weapon;
        this.armor = armor;
        this.xp = 0;
        this.level = 1;
        this.isDefending = false;
        this.isInvisible = false;
        this.nextAttackCritical = false;
    }

    @Override
    public void attack(Entity target) {
        target.takeDamage(weapon.getDamage());
    }

    @Override
    public void defend() {
        isDefending = true;
        spendMana(6);
    }

    // Overload #1: heal by a specific amount, capped at maxHP.
    @Override
    public void heal(int health) {
        hp += health;
        if (hp > maxHP) {
            hp = maxHP;
        }
    }

    // Overload #2: heal to full HP (no-arg version).
    public void heal() {
        hp = maxHP;
    }

    @Override
    public void fillMana(int mana) {
        mp += mana;
        if (mp > maxMP) {
            mp = maxMP;
        }
    }

    @Override
    public void takeDamage(int damage) {
        int reduced = damage;
        if (armor != null) {
            reduced = Math.max(0, damage - armor.getDefense());
        }
        if (isInvisible) {
            // Next enemy attack misses completely while invisible.
            isInvisible = false;
            System.out.println(Colors.CYAN + name + " vanished into the shadows! The attack missed completely!" + Colors.RESET);
            return;
        }
        if (isDefending) {
            reduced = reduced / 2;
            isDefending = false;
        }
        applyDamage(reduced, damage);
    }

    // Used by the Dragon's Fire Breath: bypasses armor and the defend flag entirely.
    public void takeRawDamage(int damage) {
        isDefending = false;
        applyDamage(damage, damage);
    }

    private void applyDamage(int reducedDamage, int originalDamage) {
        hp -= reducedDamage;
        if (hp < 0) {
            hp = 0;
        }
        int blocked = originalDamage - reducedDamage;
        System.out.println(Colors.RED + "\uD83D\uDCA5 " + name + " took " + reducedDamage + " damage!"
                + (blocked > 0 ? " (" + blocked + " blocked)" : "") + Colors.RESET);
        System.out.println("    " + name + " has " + hp + "/" + maxHP + " HP remaining.");
    }

    public boolean spendMana(int amount) {
        if (mp < amount) {
            return false;
        }
        mp -= amount;
        return true;
    }

    @Override
    public int getMaxHP() {
        return maxHP;
    }

    @Override
    public int getMaxMP() {
        return maxMP;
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

    public Armor getArmor() {
        return armor;
    }

    public int getXp() {
        return xp;
    }

    public int getLevel() {
        return level;
    }

    public boolean isDefending() {
        return isDefending;
    }

    public void setInvisible(boolean invisible) {
        this.isInvisible = invisible;
    }

    public boolean isInvisible() {
        return isInvisible;
    }

    public void setNextAttackCritical(boolean nextAttackCritical) {
        this.nextAttackCritical = nextAttackCritical;
    }

    public boolean consumeNextAttackCritical() {
        boolean wasCritical = nextAttackCritical;
        nextAttackCritical = false;
        return wasCritical;
    }

    // Restores HP and Mana to full - called after every battle win.
    public void fullRestore() {
        hp = maxHP;
        mp = maxMP;
    }

    // Returns true if this XP gain triggered a level up.
    public boolean gainXp(int amount) {
        xp += amount;
        if (xp >= XP_PER_LEVEL) {
            xp -= XP_PER_LEVEL;
            levelUp();
            return true;
        }
        return false;
    }

    private void levelUp() {
        level++;
        int oldMaxHP = maxHP;
        int oldMaxMP = maxMP;
        maxHP += 10;
        maxMP += 5;
        hp = maxHP;
        mp = maxMP;
        System.out.println(Colors.YELLOW + "\uD83C\uDF89 LEVEL UP! " + name + " is now Level " + level + "!" + Colors.RESET);
        System.out.println("   Max HP: " + oldMaxHP + " -> " + maxHP);
        System.out.println("   Max Mana: " + oldMaxMP + " -> " + maxMP);
    }

    // Each player class implements its own unique special ability.
    public abstract void specialAbility(Entity target);
}
