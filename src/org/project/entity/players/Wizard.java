// ============================================================
// FILE: src/main/java/org/project/entity/players/Wizard.java
// ============================================================
package org.project.entity.players;

import org.project.entity.Entity;
import org.project.item.armors.RobeArmor;
import org.project.item.weapons.Staff;
import org.project.util.Colors;

public class Wizard extends org.project.entity.players.Player implements org.project.entity.players.ICombatActions {

    public Wizard(String name) {
        super(name, 60, 30, new Staff(), new RobeArmor());
    }

    @Override
    public void lightAttack(Entity target) {
        System.out.println(Colors.BOLD + "\u2728  " + getName() + " (Wizard) used Light Attack!" + Colors.RESET);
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
        System.out.println(Colors.BOLD + "\u2728  " + getName() + " (Wizard) used Heavy Attack!" + Colors.RESET);
        target.takeDamage(damage);
    }

    @Override
    public void defend() {
        if (!spendMana(6)) {
            System.out.println("\u274C Not enough Mana! Forced to Light Attack.");
            return;
        }
        super.defend();
        System.out.println(Colors.CYAN + getName() + " conjures a protective ward!" + Colors.RESET);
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
        int damage = (int) (getWeapon().getDamage() * 1.8);
        System.out.println(Colors.BOLD + "\uD83D\uDD2E  " + getName() + " casts Magic Spell!" + Colors.RESET);
        target.takeDamage(damage);
        int healAmount = getMaxHP() / 5;
        heal(healAmount);
        System.out.println(Colors.GREEN + "    " + getName() + " is healed for " + healAmount + " HP!" + Colors.RESET);
    }
}
