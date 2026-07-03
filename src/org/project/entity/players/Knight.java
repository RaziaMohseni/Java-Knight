// ============================================================
// FILE: src/main/java/org/project/entity/players/Knight.java
// ============================================================
package org.project.entity.players;

import org.project.entity.Entity;
import org.project.item.armors.KnightArmor;
import org.project.item.weapons.Sword;
import org.project.util.Colors;

public class Knight extends Player implements org.project.entity.players.ICombatActions {

    public Knight(String name) {
        super(name, 45, 40, new Sword(), new KnightArmor());
    }

    @Override
    public void lightAttack(Entity target) {
        System.out.println(Colors.BOLD + "\u2694\uFE0F  " + getName() + " (Knight) used Light Attack!" + Colors.RESET);
        target.takeDamage(getWeapon().getDamage());
    }

    @Override
    public void heavyAttack(Entity target) {
        if (!spendMana(8)) {
            System.out.println("\u274C Not enough Mana! Forced to Light Attack.");
            lightAttack(target);
            return;
        }
        int damage = (int) (getWeapon().getDamage() * 1.5);
        System.out.println(Colors.BOLD + "\u2694\uFE0F  " + getName() + " (Knight) used Heavy Attack!" + Colors.RESET);
        target.takeDamage(damage);
    }

    @Override
    public void defend() {
        if (!spendMana(6)) {
            System.out.println("\u274C Not enough Mana! Forced to Light Attack.");
            return;
        }
        super.defend();
        System.out.println(Colors.CYAN + getName() + " braces behind their shield!" + Colors.RESET);
    }

    @Override
    public void heal() {
        if (!spendMana(12)) {
            System.out.println("\u274C Not enough Mana! Forced to Light Attack.");
            return;
        }
        int amount = getMaxHP() / 4;
        heal(amount);
        System.out.println(Colors.GREEN + getName() + " heals for " + amount + " HP!" + Colors.RESET);
    }

    @Override
    public void specialAbility(Entity target) {
        if (!spendMana(15)) {
            System.out.println("\u274C Not enough Mana! Forced to Light Attack.");
            lightAttack(target);
            return;
        }
        int damage = getWeapon().getDamage() * 2;
        System.out.println(Colors.BOLD + "\uD83D\uDEE1\uFE0F  " + getName() + " uses Shield Bash!" + Colors.RESET);
        target.takeDamage(damage);
        if (target instanceof org.project.entity.enemies.Enemy) {
            ((org.project.entity.enemies.Enemy) target).setStunned(true);
            System.out.println("    The enemy is stunned and will skip its next turn!");
        }
    }
}
