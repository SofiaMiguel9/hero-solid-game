package com.SofiaMiguel9.projeto.model.guide;

import java.util.Arrays;
import java.util.List;

public class Guide {
    private final List<String> entries;


    public Guide() { this.entries = Arrays.asList("1- AVOID GETTING HIT BY BARRIERS",
            "2- IF THE TIMER REACHES ZERO YOU LOSE",
            "3- PICK UP POWERUPS TO GAIN ADVANTAGES",
            "4- SUCCESSFULLY AVOIDING BARRIERS INCREASES YOUR TIMER AND SCORE",
            "5- GOOD LUCK! :)"); }

    public String getEntry(int i){
        return entries.get(i);
    }

    public int getNumberEntries(){
        return this.entries.size();
    }
}
