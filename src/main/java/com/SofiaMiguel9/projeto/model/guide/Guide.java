package com.SofiaMiguel9.projeto.model.guide;

import java.util.Arrays;
import java.util.List;
import com.SofiaMiguel9.projeto.viewer.menu.MusicPlayer;

public class Guide {
    private final List<String> entries;


    public Guide() { this.entries = Arrays.asList(
            "1- PRESS <- OR -> TO MOVE",
            "2- AVOID GETTING HIT BY BARRIERS",
            "3- IF THE TIMER REACHES ZERO YOU LOSE",
            "4- PICK UP POWERUPS TO GAIN ADVANTAGES",
            "5- AVOID BARRIERS TO INCREASE YOUR TIMER AND SCORE",
            "6- GOOD LUCK! :)"); }

    public String getEntry(int i){
        return entries.get(i);
    }

    public int getNumberEntries(){
        return this.entries.size();
    }
}
