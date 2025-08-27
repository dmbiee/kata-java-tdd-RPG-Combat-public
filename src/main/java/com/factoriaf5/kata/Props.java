package com.factoriaf5.kata;

import com.factoriaf5.kata.interfase.Entity;

public class Props implements Entity {
    private int health;
    private boolean isAlive;

    public Props(int health) {
        this.health = health;
        this.isAlive = true;
    }

    @Override
    public int getHP() {
        return health;
    }

    @Override
    public boolean getIsAlive() {
        return isAlive;
    }

    @Override
    public void receiveDamage(int damage) {
        int newHealth = this.health - damage;

        if (newHealth <= 0) {
            this.health = 0;
            this.isAlive = false;
            return;
        }
        this.health = newHealth;
    }
}
