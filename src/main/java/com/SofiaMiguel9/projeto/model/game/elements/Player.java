package com.SofiaMiguel9.projeto.model.game.elements;

import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;

public class Player extends Element {
    private boolean hasShield = false; // Indicates whether the shield is active
    private int shieldTimer = 0;       // Shield duration in game ticks

    public Player(Position position) {
        super(position);
    }

    public Player() {
        super(new Position(0, 0)); // Default position
    }

    // Check for collisions
    public boolean collidesWith(FallingElement element) {
        return element.getPosition().equals(this.getPosition());
    }

    // Activate the shield for a given duration (in ticks)
    public void activateShield(int duration) {
        this.hasShield = true;
        this.shieldTimer = duration;
        System.out.println("Shield activated for " + (duration / 60) + " seconds!");
    }

    // Update the shield state each tick
    public void updateShield() {
        if (hasShield) {
            shieldTimer--;
            System.out.println("Shield timer: " + shieldTimer); // Debug: Log remaining time

            if (shieldTimer <= 0) {
                hasShield = false; // Deactivate shield when timer runs out
                shieldTimer = 0;
                System.out.println("Shield has expired!");
            }
        }
    }

    public boolean hasShield() {
        return hasShield;
    }


}
