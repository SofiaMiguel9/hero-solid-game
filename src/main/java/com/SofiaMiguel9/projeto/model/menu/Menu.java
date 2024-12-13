package com.SofiaMiguel9.projeto.model.menu;

import java.lang.reflect.Array;

import java.util.List;


public class Menu {
    private final List<String> entries;
    private int currentEntry = 0;

    public Menu(){this.entries = Array.asList("Start", "Guide", "Exit");
    }

    public void nextEntry(){
        currentEntry++;
        if(currentEntry > this.entries.size()-1){
            currentEntry = 0;
        }
    }

    public void previousEntry(){
        currentEntry--;
        if(currentEntry<0){
            currentEntry = this.entries.size()-1;
        }
    }

    public String getEntry(int i) { return this.entries.get(i);}

    public boolean isSelected(int i){return currentEntry == i;}

    public boolean isSelectedExit(int i) {return isSelected(2);}

    public boolean isSelectedGuide(int i){return isSelected(1);}

    public boolean isSelectedStart(int i){ return isSelected(0);}

    public int getNumberEntries() {
        return this.entries.size();
    }
}
