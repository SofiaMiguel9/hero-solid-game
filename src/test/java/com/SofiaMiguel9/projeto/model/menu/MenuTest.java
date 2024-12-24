package com.SofiaMiguel9.projeto.model.menu;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MenuTest {

    private Menu menu;

    @BeforeEach
    public void setUp() {
        menu = new Menu();
    }

    @Test
    public void testNextEntry() {
        // Test initial state
        assertEquals("Start", menu.getEntry(0));

        // Move to next entry
        menu.nextEntry();
        assertEquals("Guide", menu.getEntry(1));

        // Move to next entry again
        menu.nextEntry();
        assertEquals("Exit", menu.getEntry(2));

        // Move to next entry again (wraps around)
        menu.nextEntry();
        assertEquals("Start", menu.getEntry(0));
    }

    @Test
    public void testPreviousEntry() {
        // Move to the last entry
        menu.nextEntry();
        menu.nextEntry();
        assertEquals("Exit", menu.getEntry(2));

        // Move to previous entry
        menu.previousEntry();
        assertEquals("Guide", menu.getEntry(1));

        // Move to previous entry again
        menu.previousEntry();
        assertEquals("Start", menu.getEntry(0));

        // Move to previous entry again (wraps around)
        menu.previousEntry();
        assertEquals("Exit", menu.getEntry(2));
    }

    @Test
    public void testGetEntry() {
        assertEquals("Start", menu.getEntry(0));
        assertEquals("Guide", menu.getEntry(1));
        assertEquals("Exit", menu.getEntry(2));
    }


    @Test
    public void testIsSelected() {
        assertTrue(menu.isSelected(0));  // Initially "Start" should be selected
        assertFalse(menu.isSelected(1)); // "Guide" should not be selected
        assertFalse(menu.isSelected(2)); // "Exit" should not be selected

        menu.nextEntry();
        assertTrue(menu.isSelected(1));  // After next, "Guide" should be selected
        assertFalse(menu.isSelected(0)); // "Start" should not be selected
        assertFalse(menu.isSelected(2)); // "Exit" should not be selected
    }


    @Test
    public void testIsSelectedExit() {
        assertFalse(menu.isSelectedExit());
        menu.nextEntry();
        menu.nextEntry();
        assertTrue(menu.isSelectedExit());  // "Exit" is selected
    }

    @Test
    public void testIsSelectedGuide() {
        assertFalse(menu.isSelectedGuide());
        menu.nextEntry();
        assertTrue(menu.isSelectedGuide());  // "Guide" is selected
    }

    @Test
    public void testIsSelectedStart() {
        assertTrue(menu.isSelectedStart());  // "Start" is initially selected
        menu.nextEntry();
        assertFalse(menu.isSelectedStart());  // "Start" should not be selected after moving
    }


    @Test
    public void testGetNumberEntries() {
        assertEquals(3, menu.getNumberEntries());  // The number of entries should be 3 ("Start", "Guide", "Exit")
    }

}
