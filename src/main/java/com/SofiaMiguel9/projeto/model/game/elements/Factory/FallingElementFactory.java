package com.SofiaMiguel9.projeto.model.game.elements.Factory;


import com.SofiaMiguel9.projeto.model.Position;

public interface FallingElementFactory {
    FallingElement createFallingElement(Position position, int speed);



}