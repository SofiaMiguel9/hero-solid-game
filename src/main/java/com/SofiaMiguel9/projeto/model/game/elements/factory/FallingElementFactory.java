package com.SofiaMiguel9.projeto.model.game.elements.factory;

public class FallingElementFactory {
    public FallingElement createFallingElement(String type, int x, int y, int speed) {
        if (type == null) {
            return null;
        }

        if (type.equalsIgnoreCase("barrier")) {
            return new Barrier(x, y, speed);

        } else if (type.equalsIgnoreCase("powerup")) {
            return new Powerup(x, y, speed);
        }

        return null;
    }
}
