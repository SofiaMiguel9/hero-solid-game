package com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers;

import com.SofiaMiguel9.projeto.model.game.arena.Arena;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.game.elements.Player;
import com.SofiaMiguel9.projeto.model.Position;
import com.googlecode.lanterna.graphics.TextGraphics;

public abstract class Barrier implements FallingElement {
    private Position position;
    private int speed;

    public Barrier(int x, int y, int speed) {
        this.position = new Position(x, y);
        this.speed = speed;
    }

    public abstract void draw(TextGraphics graphics);

    public abstract void applyEffects(Arena arena);

    @Override
    public void update() {
        position.move(0, speed); // Move downwards based on speed
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public int getSpeed() {
        return speed;
    }

    @Override
    public boolean collidesWith(Player player) {
        return position.getX() == player.getPosition().getX() &&
                position.getY() == player.getPosition().getY();
    }
}