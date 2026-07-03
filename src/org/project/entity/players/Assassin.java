// ============================================================
// FILE: src/main/java/org/project/entity/players/Assassin.java
// ============================================================
package org.project.entity.players;

import org.project.entity.Entity;
import org.project.item.armors.LeatherArmor;
import org.project.item.weapons.Dagger;
import org.project.util.Colors;

public class Assassin extends Player implements ICombatActions {

    public Assassin(String name) {
        super(name, 35, 50, new Dagger(), new LeatherArmor());
    }

    @Override
    public void lightAttack(Entity target) {
        int damage = getWeapon().getDamage();
        if (consumeNextAttackCritical()) {
            damage *= 2;
            System.out.println(Colors.BOLD + "\uD83D\uDDE1\uFE0F  " + getName() + " (Assassin) strikes from the shadows for double damage!" + Colors.RESET);
        } else {
            System.out.println(Colors.BOLD + "\uD83D\uDDE1\uFE0F  " + getName() + " (Assassin) used Light Attack!" + Colors.RESET);
        }
        target.takeDamage(damage);
    }

    @Override
    public void heavyAttack(Entity target) {
        if (!spendMana(8)) {
            System.out.println("\u274C Not enough Mana! Forced to Light Attack.");
            lightAttack(target);
            return;
        }
        int damage = (int) (getWeapon().getDamage() * 1.5);
        if (consumeNextAttackCritical()) {
            damage *= 2;
        }
        System.out.println(Colors.BOLD + "\uD83D\uDDE1\uFE0F  " + getName() + " (Assassin) used Heavy Attack!" + Colors.RESET);
        target.takeDamage(damage);
    }

    @Override
    public void defend() {
        if (!spendMana(6)) {
            System.out.println("\u274C Not enough Mana! Forced to Light Attack.");
            return;
        }
        super.defend();
        System.out.println(Colors.CYAN + getName() + " readies a parry!" + Colors.RESET);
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
        setInvisible(true);
        setNextAttackCritical(true);
        System.out.println(Colors.BOLD + "\uD83D\uDC64  " + getName() + " vanishes into Invisibility!" + Colors.RESET);
        System.out.println("    The next enemy attack will miss, and " + getName() + "'s next strike will be a critical hit!");
    }
}
