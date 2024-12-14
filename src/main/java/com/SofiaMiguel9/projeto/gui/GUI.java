package com.SofiaMiguel9.projeto.gui;


import com.SofiaMiguel9.projeto.model.Position;

import java.io.IOException;

public interface GUI {

    void refresh() throws IOException;

    void close() throws IOException;

    void clear();

    void drawText(Position position, String text, String color);

    void drawHero();

    void drawScore();

    void drawTimer();



}
