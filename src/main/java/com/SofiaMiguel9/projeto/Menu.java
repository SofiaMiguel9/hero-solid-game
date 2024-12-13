package com.SofiaMiguel9.projeto;

import java.util.Arrays;
import java.util.List;

public class Menu {
    private final List<String> entries;
    private int currentEntry = 0;

    public Menu() {
        this.entries = Arrays.asList("Start", "Guide", "Exit");
    }

    public void nextEntry() {
        currentEntry++;
        if (currentEntry > this.entries.size() - 1) {
            currentEntry = 0;
        }
    }

    public void previousEntry() {
        currentEntry--;
        if (currentEntry < 0) {
            currentEntry = this.entries.size() - 1;
        }
    }

    public String getEntry(int i) {
        return this.entries.get(i);
    }

    public boolean isSelected(int i) {
        return currentEntry == i;
    }

    public boolean isSelectedStart() {
        return entries.get(currentEntry).equals("Start");
    }

    public boolean isSelectedGuide() {
        return entries.get(currentEntry).equals("Guide");
    }

    public boolean isSe