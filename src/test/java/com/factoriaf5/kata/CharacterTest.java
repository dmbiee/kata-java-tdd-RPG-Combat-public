package com.factoriaf5.kata;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.EnumSet;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

public class CharacterTest {

    Character character1;
    Character character2;

    @BeforeEach
    void createCharacters() {
        character1 = new Character(10);
        character2 = new Character(10);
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
    @Tag("task:2")
    @DisplayName("The character can't deal damage to himself.")
    void testDealDamage_When_CharacterIsAtacking_Himself() {
        int damage = 500;
        int expected = 1000;

        character1.dealDamage(damage, character1);
        int result = character1.getHP();

        assertThat(result, is(equalTo(expected)));
    }

    @Test
    @Tag("task:2")
    @DisplayName("The character can't heal to other character.")
    void testHeal_When_CharacterIsHealing_OtherCharacter() {
        int damage = 300;
        int heal = 100;
        int expected = 700;

        character1.dealDamage(damage, character2);
        character1.heal(heal, character2);
        int result = character2.getHP();

        assertThat(result, is(equalTo(expected)));
    }

    @Test
    @Tag("task:2")
    @DisplayName("The character who is damaged, should loose 500 + 50% hp.")
    void testDealDamage_Character5lvlUp() {
        int damage = 500;
        int expected = 250;

        character1.setLvl(10);
        character2.setLvl(1);
        character1.dealDamage(damage, character2);
        int result = character2.getHP();

        assertThat(result, is(equalTo(expected)));
    }

    @Test
    @Tag("task:2")
    @DisplayName("The character who is damaged, should loose 500 - 50% hp.")
    void testDealDamage_Character5lvlDownp() {
        int damage = 500;
        int expected = 750;

        character1.setLvl(1);
        character2.setLvl(10);
        character1.dealDamage(damage, character2);
        int result = character2.getHP();

        assertThat(result, is(equalTo(expected)));
    }

    @Test
    @Tag("task:4")
    @DisplayName("The character cant damage same faction.")
    void testDealDamage_SameFaction() {
        int damage = 100;
        int expected = 1000;

        character1.setFaction(Faction.Legion_Sun);
        character2.setFaction(Faction.Legion_Sun);
        character1.dealDamage(damage, character2);
        int result = character2.getHP();

        assertThat(result, is(equalTo(expected)));
    }

    @Test
    @Tag("task:4")
    @DisplayName("The character can damage different faction.")
    void testDealDamage_DifferentFaction() {
        int damage = 500;
        int expected = 500;

        character1.setFaction(Faction.Legion_Sun);
        character2.setFaction(Faction.Shadows_Gray_Forest);
        character1.dealDamage(damage, character2);
        int result = character2.getHP();

        assertThat(result, is(equalTo(expected)));
    }

    @Test
    @Tag("task:4")
    @DisplayName("The character cant heal different faction.")
    void testHeal_DifferentFaction() {
        int damage = 200;
        int heal = 100;
        int expected = 800;

        character1.setFaction(Faction.Legion_Sun);
        character2.setFaction(Faction.Shadows_Gray_Forest);

        character1.dealDamage(damage, character2);
        character1.heal(heal, character2);

        int result = character2.getHP();

        assertThat(result, is(equalTo(expected)));
    }

    @Test
    @Tag("task:4")
    @DisplayName("The character can heal different faction.")
    void testHeal_SameFaction() {
        int damage = 200;
        int heal = 100;
        int expected = 900;

        character1.dealDamage(damage, character2);

        character1.setFaction(Faction.Legion_Sun);
        character2.setFaction(Faction.Legion_Sun);

        character1.heal(heal, character2);

        int result = character2.getHP();

        assertThat(result, is(equalTo(expected)));
    }

}
