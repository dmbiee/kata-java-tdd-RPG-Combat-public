package com.factoriaf5.kata;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

public class RangedFighterTest {

    RangedFighter player;
    Character availableTarget;
    Character unavailableTarget;

    @BeforeEach
    void createCharacters() {
        player = new RangedFighter(50);
        availableTarget = new Character(65);
        unavailableTarget = new Character(10);
    }

    @Test
    @Tag("task:3")
    @DisplayName("The character can hit available target and remove 200 hp from it.")
    void testDealDamage_toAvailableTarget() {
        int damage = 200;
        int expected = 800;

        player.dealDamage(damage, availableTarget);

        int result = availableTarget.getHP();

        assertThat(result, is(equalTo(expected)));
    }

    @Test
    @Tag("task:3")
    @DisplayName("The character cannot hit available target and remove hp from it.")
    void testDealDamage_toUnAvailableTarget() {
        int damage = 200;
        int expected = 1000;

        player.dealDamage(damage, unavailableTarget);

        int result = unavailableTarget.getHP();

        assertThat(result, is(equalTo(expected)));
    }
}
