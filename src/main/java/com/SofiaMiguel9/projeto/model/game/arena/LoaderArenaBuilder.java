package com.SofiaMiguel9.projeto.model.game.arena;

import com.SofiaMiguel9.projeto.model.game.elements.Player;
import com.SofiaMiguel9.projeto.model.game.elements.Score;
import com.SofiaMiguel9.projeto.model.game.elements.Timer;
import com.SofiaMiguel9.projeto.model.game.elements.Wall;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LoaderArenaBuilder extends ArenaBuilder {

    private String filePath;
    public LoaderArenaBuilder(String filePath) throws IOException{
        this.filePath = filePath;
    }


    @Override
    protected int getWidth() {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line = reader.readLine();
            return Integer.parseInt(line.trim());
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override
    protected int getHeight() {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))){
            reader.readLine();
            String line = reader.readLine();
            return Integer.parseInt(line.trim());
        } catch (IOException | NumberFormatException e){
            e.printStackTrace();
            return 0;
        }
    }

    @Override
    protected Player createPlayer() {
        return new Player(5, 5);
    }

    @Override
    protected Timer createTimer() {
        return new Timer(40);
    }

    @Override
    protected Score createScore() {
        return new Score(0);
    }

    @Override
    protected List<Wall> createWalls() {
        List<Wall> walls = new ArrayList<>();

        int width = getWidth();
        int height = getHeight();

        //parede da esquerda


        //parede da direita

        //parede de cima


        //parede de baixo


        return walls;

    }
}
