package com.SofiaMiguel9.projeto.model.game.elements;

import static org.junit.jupiter.api.Assertions.*;

import com.SofiaMiguel9.projeto.model.game.elements.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class PlayerTest {

    private Player player;

    @BeforeEach
    void setUp() {
        player = new Player(); // Instantiate a Player before each test
    }

    @Test
    void testActivateShield() {
        player.activateShield(120); // Activate shield for 120 ticks

        assertTrue(player.hasShield(), "Shield should be active after activation");
    }

    @Test
    void testUpdateShieldDeactivation() {
        player.activateShield(2); // Activate shield for 2 ticks

        player.updateShield(); // First tick
        assertTrue(player.hasShield(), "Shield should still be active after first tick");

        player.updateShield(); // Second tick
        assertFalse(player.hasShield(), "Shield should be deactivated after timer runs out");
    }

    @Test
    void testShieldExpiration() {
        player.activateShield(1); // Activate shield for 1 tick

        player.updateShield(); // First tick
        assertFalse(player.hasShield(), "Shield should be expired after one tick");
    }

    @Test
    void testShieldTimerDecrement() {
        player.activateShield(3); // Activate shield for 3 ticks

        // Check initial state
        assertTrue(player.hasShield(), "Shield should be active initially");

        player.updateShield(); // First tick
        assertTrue(player.hasShield(), "Shield should still be active after first tick");

        player.updateShield(); // Second tick
        assertTrue(player.hasShield(), "Shield should still be active after second tick");

        player.updateShield(); // Third tick
        assertFalse(player.hasShield(), "Shield should be expired after three ticks");
    }
}
