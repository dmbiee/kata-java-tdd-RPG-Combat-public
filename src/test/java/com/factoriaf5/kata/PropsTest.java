package com.factoriaf5.kata;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

public class PropsTest {

    private Props prop;
    private MeleeFighter meleeFighter;

    @BeforeEach
    void setUp() {
        prop = new Props(2000);
        meleeFighter = new MeleeFighter(1);
    }

    @Test
    @Tag("task: 5")
    @DisplayName("Character can deal damage to a Prop")
    void testCharacterDealsDamageToProp() {

        int damage = 300;
        int expected = 1700;

        meleeFighter.dealDamage(damage, prop);

        int result = prop.getHP();

        assertThat(result, is(equalTo(expected)));
        assertTrue(prop.getIsAlive());
    }

    @Test
    @Tag("task: 5")
    @DisplayName("Character can destroy a Prop by dealing enough damage")
    void testCharacterDestroysProp() {
        int damage = 2000;
        int expected = 0;

        meleeFighter.dealDamage(damage, prop);

        int result = prop.getHP();

        assertThat(result, is(equalTo(expected)));
        assertFalse(prop.getIsAlive());
    }
}
