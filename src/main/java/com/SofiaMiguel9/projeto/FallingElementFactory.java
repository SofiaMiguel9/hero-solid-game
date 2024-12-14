package com.SofiaMiguel9.projeto;

import com.SofiaMiguel9.projeto.Barriers.Barrier;

public class FallingElementFactory {

    public enum ElementType {
        BARRIER, POWERUP
    }

    // Factory method to create FallingElements based on type
    public FallingElement createFallingElement(ElementType type, int x, int y, int speed) {
        if (type == null) {
            throw new IllegalArgumentException("Element type cannot be null.");
        }

        // Create a FallingElement based on the type
        switch (type) {
            case BARRIER:
                return new Barrier(x, y, speed);  // Assuming you have a Barrier class
            case POWERUP:
                return new Powerup(x, y, speed);  // Assuming you have a PowerUp class
            default:
                throw new IllegalArgumentException("Unknown element type: " + type);
        }
    }
}
