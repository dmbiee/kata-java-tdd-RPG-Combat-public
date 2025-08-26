package com.factoriaf5.kata;

public class RangedFighter extends Character {

    private static final int RANGE_ATTACK = 20;

    public RangedFighter(int position) {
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
