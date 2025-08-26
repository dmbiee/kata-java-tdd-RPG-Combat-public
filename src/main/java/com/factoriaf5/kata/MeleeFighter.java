package com.factoriaf5.kata;

public class MeleeFighter extends Character {

    private static final int RANGE_ATTACK = 2;

    public MeleeFighter(int position) {
        super(position);
    }

    @Override
    public void dealDamage(int damage, Character target) {
        if (!isInRange(target)) {
            return;
        }
        super.dealDamage(damage, target);
    }

    public boolean isInRange(Character target) {
        int distance = Math.abs(this.getPosition() - target.getPosition());
        return distance <= RANGE_ATTACK;
    }
}
