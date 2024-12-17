package com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps;

import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.arena.Arena;
import com.SofiaMiguel9.projeto.model.game.elements.Element;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.game.elements.Player;


public class ClockPowerup extends Element implements FallingElement {
    private final int speed;

    // Construtor correto: passa Position diretamente
    public ClockPowerup(Position position, int speed) {
        super(position); // Chama o construtor da classe pai com Position
        this.speed = speed;
    }

    @Override
    public void update() {
        setPosition(new Position(getPosition().getX(), getPosition().getY() + speed));
    }

    @Override
    public int getSpeed() {
        return speed;
    }

    // Aplica o efeito do powerup ao Arena
    public void applyEffect(Arena arena) {
        arena.activateClockPowerup();

    }

    @Override
    public boolean collidesWith(Player player) {

        return this.getPosition().equals(player.getPosition());
    }

    @Override
    public void setPosition(int x, double y) {
        this.setPosition(new Position(x, (int) y));

    }
}