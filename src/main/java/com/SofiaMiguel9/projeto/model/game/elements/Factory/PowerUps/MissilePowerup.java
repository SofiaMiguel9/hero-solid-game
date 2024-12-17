package com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps;

import com.SofiaMiguel9.projeto.model.game.arena.Arena;
import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.game.elements.Player;
import com.googlecode.lanterna.graphics.TextGraphics;

public class MissilePowerup implements FallingElement {
    private Position position;
    private int speed;// New field to control the width of the barrier

    public MissilePowerup(Position position, int speed) {
        this.position = position;
        this.speed = speed;
    }

    @Override
    public void update() {
        position = new Position(position.getX(), position.getY() + speed);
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
        // Check if the player's position overlaps with the powerup
        int playerX = player.getPosition().getX();
        int playerY = player.getPosition().getY();
        int powerupX = this.position.getX();
        int powerupY = this.position.getY();

        return playerX == powerupX && playerY == powerupY;
    }


    @Override
    public void setPosition(int x, double y) {
        this.position = new Position(x, (int) y); // Update the position
    }
}
