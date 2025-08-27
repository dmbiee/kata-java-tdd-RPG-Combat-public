package com.factoriaf5.kata;

import com.factoriaf5.kata.interfase.Entity;

public class Character implements Entity {

    private int hp;
    private boolean isAlive;
    private int lvl;
    private int position;
    private Faction faction;

    private static final int MAX_HP = 1000;
    private static final int DEATH_HP = 0;
    private static final int START_LVL = 1;

    public Character(int position) {
        this.position = position;
        this.hp = MAX_HP;
        this.lvl = START_LVL;
        this.isAlive = true;
    }

    @Override
    public int getHP() {
        return hp;
    }

    @Override
    public boolean getIsAlive() {
        return isAlive;
    }

    @Override
    public void receiveDamage(int damage) {
        if (damage > getHP()) {
            setHp(DEATH_HP);
            setAlive(false);
            return;
        }
        setHp(getHP() - damage);
    }

    public void dealDamage(int damage, Character target) {
        if (this.equals(target) || this.isTeammate(target)) {
            return;
        }
        int compareLevel = this.lvl - target.lvl;

        if (compareLevel >= 5) {
            target.receiveDamage((int) (damage * 1.5));
            return;
        }

        if (compareLevel <= -5) {
            target.receiveDamage((int) (damage * 0.5));
            return;
        }

        target.receiveDamage(damage);
    }

    public void dealDamage(int damage, Props target) {
        target.receiveDamage(damage);
    }

    public void heal(int hp, Character player) {
        if (!(this.equals(player) || this.isTeammate(player))) {
            return;
        }
        if (!player.getIsAlive()) {
            return;
        }
        if (player.getHP() + hp > MAX_HP) {
            player.setHp(MAX_HP);
            return;
        }
        player.setHp(player.getHP() + hp);
    }

    public boolean isTeammate(Character target) {
        if (this.getFaction() == null || target.getFaction() == null) {
            return false;
        }
        return this.getFaction() == target.getFaction();
    }

    public Faction getFaction() {
        return faction;
    }

    public int getPosition() {
        return position;
    }

    public int getLvl() {
        return lvl;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public void setAlive(boolean isAlive) {
        this.isAlive = isAlive;
    }

    public void setLvl(int lvl) {
        this.lvl = lvl;
    }

    public void setFaction(Faction faction) {
        this.faction = faction;
    }
}
