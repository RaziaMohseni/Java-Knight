// ============================================================
// FILE: src/main/java/org/project/Main.java
// ============================================================
package org.project;

import org.project.entity.enemies.Dragon;
import org.project.entity.enemies.Enemy;
import org.project.entity.enemies.Goblin;
import org.project.entity.enemies.Skeleton;
import org.project.entity.enemies.Vampire;
import org.project.entity.players.Assassin;
import org.project.entity.players.ICombatActions;
import org.project.entity.players.Knight;
import org.project.entity.players.Player;
import org.project.entity.players.Wizard;
import org.project.location.Location;
import org.project.util.Colors;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final Random RANDOM = new Random();

    // Key state - all 3 are required to unlock Dragon's Castle.
    private static boolean hasGoblinKey = false;
    private static boolean hasSkeletonKey = false;
    private static boolean hasVampireKey = false;

    public static void main(String[] args) {
        printWelcomeBanner();

        Player player = createPlayer();

        List<Location> locations = buildLocations();
        Location currentLocation = locations.get(0);

        boolean gameRunning = true;

        while (gameRunning && player.isAlive()) {
            System.out.println();
            System.out.println(Colors.CYAN + "=== [" + currentLocation.getName() + "] ===" + Colors.RESET);

            Enemy enemyTemplate = currentLocation.spawnRandomEnemy();
            Enemy enemy = spawnFreshEnemy(enemyTemplate);

            if (enemy != null) {
                System.out.println("\u26A0\uFE0F  A wild " + enemy.getName() + " appears!");
            } else {
                System.out.println("It's quiet here. Nothing stirs.");
            }

            System.out.println();
            System.out.println("What will you do?");
            System.out.println("  1. Fight!");
            System.out.println("  2. Move to another location");

            // All 3 keys (Goblin, Skeleton, Vampire) required to unlock Dragon's Castle
            boolean dragonCastleUnlocked = hasGoblinKey && hasSkeletonKey && hasVampireKey;
            if (dragonCastleUnlocked) {
                System.out.println("  3. \uD83C\uDFF0 Enter the Dragon's Castle");
            }

            printKeyStatus();

            int maxChoice = dragonCastleUnlocked ? 3 : 2;
            int choice = readInt("> ", 1, maxChoice);

            if (choice == 1) {
                if (enemy == null) {
                    System.out.println("There is nothing to fight here right now.");
                    continue;
                }
                boolean playerWon = runCombat(player, enemy);
                if (!playerWon) {
                    gameRunning = false;
                    break;
                }
            } else if (choice == 2) {
                currentLocation = chooseLocation(locations, dragonCastleUnlocked);
            } else if (choice == 3) {
                currentLocation = locations.stream()
                        .filter(loc -> loc.getName().equals("Dragon's Castle"))
                        .findFirst()
                        .orElse(currentLocation);

                System.out.println();
                System.out.println("\uD83C\uDFF0 " + player.getName() + " enters the Dragon's Castle...");
                System.out.println("\uD83D\uDC09 THE DRAGON AWAKENS! THE GROUND TREMBLES!");

                Dragon dragon = new Dragon();
                System.out.println("[Dragon - " + dragon.getHp() + "/" + dragon.getMaxHP() + " HP]");

                boolean playerWon = runCombat(player, dragon);
                if (playerWon) {
                    printVictoryBanner(player);
                    gameRunning = false;
                } else {
                    gameRunning = false;
                }
            }
        }

        if (!player.isAlive()) {
            printGameOverBanner();
        }

        SCANNER.close();
    }

    private static void printWelcomeBanner() {
        System.out.println("\u2554\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2557");
        System.out.println("\u2551   WELCOME TO JAVA KNIGHT \u2694\uFE0F  \u2551");
        System.out.println("\u255A\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u255D");
    }

    private static Player createPlayer() {
        System.out.print("Enter your hero's name: ");
        String name = SCANNER.nextLine().trim();
        if (name.isEmpty()) {
            name = "Hero";
        }

        System.out.println("Choose your class:");
        System.out.println("  1. Knight  \u2694\uFE0F   HP: 45 | Mana: 40 | Damage: 12");
        System.out.println("  2. Wizard  \uD83E\uDDD9   HP: 60 | Mana: 30 | Damage: 8");
        System.out.println("  3. Assassin \uD83D\uDDE1\uFE0F  HP: 35 | Mana: 50 | Damage: 10");

        int classChoice = readInt("> ", 1, 3);

        // Declared as type Player, instantiated as a specific subclass - polymorphism.
        Player player;
        if (classChoice == 1) {
            player = new Knight(name);
        } else if (classChoice == 2) {
            player = new Wizard(name);
        } else {
            player = new Assassin(name);
        }
        return player;
    }

    private static List<Location> buildLocations() {
        Location darkForest = new Location("Dark Forest", Arrays.asList(new Goblin(), new Skeleton()));
        Location cursedSwamp = new Location("Cursed Swamp", Arrays.asList(new Vampire(), new Goblin()));
        Location hauntedRuins = new Location("Haunted Ruins", Arrays.asList(new Skeleton(), new Vampire()));
        Location dragonsCastle = new Location("Dragon's Castle", Arrays.asList(new Dragon()));

        return Arrays.asList(darkForest, cursedSwamp, hauntedRuins, dragonsCastle);
    }

    // Creates a brand-new instance matching the template's type, so each fight starts
    // with full HP and reset flags (e.g. Skeleton's resurrection) rather than reusing state.
    private static Enemy spawnFreshEnemy(Enemy template) {
        if (template == null) {
            return null;
        }
        if (template instanceof Goblin) {
            return new Goblin();
        } else if (template instanceof Skeleton) {
            return new Skeleton();
        } else if (template instanceof Vampire) {
            return new Vampire();
        } else if (template instanceof Dragon) {
            return new Dragon();
        }
        return null;
    }

    private static Location chooseLocation(List<Location> locations, boolean dragonCastleUnlocked) {
        System.out.println();
        System.out.println("Where would you like to go?");
        int index = 1;
        for (Location loc : locations) {
            if (loc.getName().equals("Dragon's Castle") && !dragonCastleUnlocked) {
                continue;
            }
            System.out.println("  " + index + ". " + loc.getName());
            index++;
        }

        int maxChoice = dragonCastleUnlocked ? locations.size() : locations.size() - 1;
        int choice = readInt("> ", 1, maxChoice);

        int count = 0;
        for (Location loc : locations) {
            if (loc.getName().equals("Dragon's Castle") && !dragonCastleUnlocked) {
                continue;
            }
            count++;
            if (count == choice) {
                return loc;
            }
        }
        return locations.get(0);
    }

    private static void printKeyStatus() {
        System.out.println();
        System.out.println(Colors.YELLOW + "\uD83D\uDDDD\uFE0F Keys: [Goblin " + (hasGoblinKey ? "\u2705" : "\u274C") + "] [Skeleton "
                + (hasSkeletonKey ? "\u2705" : "\u274C") + "] [Vampire " + (hasVampireKey ? "\u2705" : "\u274C") + "]" + Colors.RESET);
    }

    // Runs a full turn-based combat encounter. Returns true if the player survives and wins,
    // false if the player dies during the fight.
    private static boolean runCombat(Player player, Enemy enemy) {
        System.out.println();
        System.out.println("You chose to FIGHT!");

        while (player.isAlive() && enemy.isAlive()) {
            System.out.println();
            System.out.println("[" + player.getName() + " - " + player.getHp() + "/" + player.getMaxHP() + " HP | "
                    + player.getMp() + "/" + player.getMaxMP() + " Mana]  [" + enemy.getName() + " - " + enemy.getHp()
                    + "/" + enemy.getMaxHP() + " HP]");
            System.out.println("\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500");

            playerTurn(player, enemy);

            if (!enemy.isAlive()) {
                // Skeleton gets a chance to resurrect instead of dying, the first time only.
                if (enemy instanceof Skeleton) {
                    Skeleton skeleton = (Skeleton) enemy;
                    boolean revived = skeleton.tryResurrect();
                    if (revived) {
                        continue;
                    }
                }
                break;
            }

            System.out.println();
            System.out.println(enemy.getName() + "'s Turn:");
            if (enemy.isStunned()) {
                System.out.println(enemy.getName() + " is stunned and skips its turn!");
                enemy.setStunned(false);
            } else {
                enemy.performAction(player);
            }
        }

        if (!player.isAlive()) {
            return false;
        }

        // Victory! Handle differently for the Dragon (win condition) vs normal enemies.
        if (enemy instanceof Dragon) {
            // Defeating the Dragon is the win condition - ends the game, no loot/XP.
            return true;
        }

        handleEnemyDefeated(player, enemy);
        return true;
    }

    private static void playerTurn(Player player, Enemy enemy) {
        System.out.println("Your Turn:");
        System.out.println("  1. Light Attack        (0 Mana)");
        System.out.println("  2. Heavy Attack         (-8 Mana)");
        System.out.println("  3. Defend               (-6 Mana)");
        System.out.println("  4. Heal                 (-12 Mana)");
        System.out.println("  5. Special Ability       (-15 Mana)");

        int choice = readInt("> ", 1, 5);

        ICombatActions actions = (ICombatActions) player;

        if (player.getMp() <= 0 && choice != 1) {
            System.out.println("\u274C Not enough Mana! Forced to Light Attack.");
            choice = 1;
        }

        switch (choice) {
            case 1:
                actions.lightAttack(enemy);
                break;
            case 2:
                actions.heavyAttack(enemy);
                break;
            case 3:
                actions.defend();
                break;
            case 4:
                actions.heal();
                break;
            case 5:
                actions.specialAbility(enemy);
                break;
            default:
                actions.lightAttack(enemy);
        }

        System.out.println("    " + player.getName() + " Mana: " + player.getMp() + "/" + player.getMaxMP());
    }

    private static void handleEnemyDefeated(Player player, Enemy enemy) {
        System.out.println();
        System.out.println(Colors.GREEN + "\u2705 " + player.getName() + " defeated the " + enemy.getName() + "!" + Colors.RESET);

        boolean leveledUp = player.gainXp(enemy.getXpReward());
        System.out.println(Colors.YELLOW + "\u2B50 Gained " + enemy.getXpReward() + " XP!" + Colors.RESET);

        // 20% chance to drop the matching key when defeating Goblin, Skeleton, or Vampire.
        if (enemy instanceof Goblin && !hasGoblinKey && RANDOM.nextInt(100) < 20) {
            hasGoblinKey = true;
            System.out.println(Colors.YELLOW + "\uD83D\uDDDD\uFE0F The Goblin dropped the Goblin Key! [Keys: " + countKeys() + "/3]" + Colors.RESET);
        } else if (enemy instanceof Skeleton && !hasSkeletonKey && RANDOM.nextInt(100) < 20) {
            hasSkeletonKey = true;
            System.out.println(Colors.YELLOW + "\uD83D\uDDDD\uFE0F The Skeleton dropped the Skeleton Key! [Keys: " + countKeys() + "/3]" + Colors.RESET);
        } else if (enemy instanceof Vampire && !hasVampireKey && RANDOM.nextInt(100) < 20) {
            hasVampireKey = true;
            System.out.println(Colors.YELLOW + "\uD83D\uDDDD\uFE0F The Vampire dropped the Vampire Key! [Keys: " + countKeys() + "/3]" + Colors.RESET);
        }

        player.fullRestore();
        System.out.println("\uD83D\uDC8A HP and Mana restored to full.");
    }

    private static int countKeys() {
        int count = 0;
        if (hasGoblinKey) count++;
        if (hasSkeletonKey) count++;
        if (hasVampireKey) count++;
        return count;
    }

    private static void printVictoryBanner(Player player) {
        System.out.println();
        System.out.println("\u2554\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2557");
        System.out.println("\u2551   \uD83C\uDFC6 VICTORY! THE CURSE IS BROKEN! \u2551");
        System.out.println("\u2551   " + player.getName() + " saved the land of Javanest! \u2551");
        System.out.println("\u255A\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u255D");
    }

    private static void printGameOverBanner() {
        System.out.println();
        System.out.println("\u2554\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2557");
        System.out.println("\u2551   \uD83D\uDC80 GAME OVER \u2014 You have fallen. \u2551");
        System.out.println("\u255A\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u255D");
    }

    // Reads an integer from input, looping until a valid value within [min, max] is entered.
    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // fall through to error message below
            }
            System.out.println("\u26A0\uFE0F Invalid choice. Please enter a number between " + min + " and " + max + ".");
        }
    }
}
