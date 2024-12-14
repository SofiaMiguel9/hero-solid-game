package com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps;

import com.SofiaMiguel9.projeto.model.game.arena.Arena;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.game.elements.Player;
import com.SofiaMiguel9.projeto.model.Position;
import com.googlecode.lanterna.graphics.TextGraphics;

public abstract class Powerup implements FallingElement {
    protected Position position;
    protected int speed;

    public Powerup(int x, int y, int speed) {
        this.position = new Position(x, y);
        this.speed = speed;
    }


    public abstract void draw(TextGraphics graphics); // Abstract draw method
    public abstract void applyEffects(Arena arena);

    @Override
    public Position getPosition() {
        return position;
    }


    @Override
    public int getSpeed() {
        return speed;
    }

    @Override
    public void update() {
        // No default behavior for update in the base class
    }

    @Override
    public boolean collidesWith(Player player) {
        return position.getX() == player.getPosition().getX() &&
                position.getY() == player.getPosition().getY();
    }

}