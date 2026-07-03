// ============================================================
// FILE: src/main/java/org/project/location/Location.java
// ============================================================
package org.project.location;

import org.project.entity.enemies.Enemy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Location {
    private String name;
    private List<Enemy> possibleEnemies;

    private static final Random RANDOM = new Random();

    // Overload #1: a location with no enemies defined yet.
    public Location(String name) {
        this.name = name;
        this.possibleEnemies = new ArrayList<>();
    }

    // Overload #2: a location with a defined pool of enemy types that can spawn here.
    public Location(String name, List<Enemy> possibleEnemies) {
        this.name = name;
        this.possibleEnemies = possibleEnemies;
    }

    public String getName() {
        return name;
    }

    public List<Enemy> getPossibleEnemies() {
        return Collections.unmodifiableList(possibleEnemies);
    }

    // Picks a random enemy "template" from this location's pool. The caller is expected
    // to spawn a *new* instance of that enemy's class (the templates here are reused only
    // to know which enemy types belong to this location).
    public Enemy spawnRandomEnemy() {
        if (possibleEnemies.isEmpty()) {
            return null;
        }
        int index = RANDOM.nextInt(possibleEnemies.size());
        return possibleEnemies.get(index);
    }
}
