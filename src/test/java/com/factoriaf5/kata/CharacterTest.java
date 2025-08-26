package com.factoriaf5.kata;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

public class CharacterTest {

    Character character1;
    Character character2;

    @BeforeEach
    void createCharacters() {
        character1 = new Character();
        character2 = new Character();
    }

    @Test
    @Tag("task:1")
    @DisplayName("The character who is damaged, should lose 200 hp.")
    void testDealDamage_CharacterStillAlive() {
        int damage = 400;
        int expected = 600;

        character1.dealDamage(damage, character2);

        int result = character2.getHP();

        assertThat(result, is(equalTo(expected)));
    }

    @Test
    @Tag("task:1")
    @DisplayName("The character who is damaged, should die and his hp should be 0.")
    void testDealDamage_CharacterDeath() {
        int expected = 0;

        character1.dealDamage(1200, character2);
        int result = character2.getHP();

        assertThat(result, is(equalTo(expected)));
        assertFalse(character2.getIsAlive());
    }

    @Test
    @Tag("task:1")
    @DisplayName("The character who is healed, should have 900hp.")
    void testHealCharacter_into900hp() {
        int damage = 200;
        int heal = 100;
        int expected = 900;

        character1.dealDamage(damage, character2);
        character2.heal(heal, character2);

        int result = character2.getHP();

        assertThat(result, is(equalTo(expected)));
    }

    @Test
    @Tag("task:1")
    @DisplayName("The character who is healed, should have 1000hp.")
    void testHealCharacter_to_fullHP() {
        int damage = 200;
        int heal = 300;
        int expected = 1000;

        character1.dealDamage(damage, character2);
        character2.heal(heal, character2);

        int result = character2.getHP();

        assertThat(result, is(equalTo(expected)));
    }

    @Test
    @Tag("task:1")
    @DisplayName("The character who is healed, you cant heal a dead character.")
    void testHealCharacter_WhenCharacter_isDead() {
        int damage = 1200;
        int heal = 300;
        int expected = 0;

        character1.dealDamage(damage, character2);
        character2.heal(heal, character2);
        int result = character2.getHP();

        assertThat(result, is(equalTo(expected)));
        assertFalse(character2.getIsAlive());
    }

    @Test
    void testHeal() {

    }

}
