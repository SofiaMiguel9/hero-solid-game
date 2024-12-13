package com.SofiaMiguel9.projeto;

public class FallingElementFactory {
    public enum ElementType {
        BARRIER, POWERUP
    }

    public FallingElement createFallingElement(String type, int x, int y, int speed) {
        if (type == null) {
            throw new IllegalArgumentException("Element type cannot be null.");
        }

        return switch (type) {
            case BARRIER -> new Barrier(x, y, speed);
            case POWERUP -> new Powerup(x, y, speed);
        };
    }
}
