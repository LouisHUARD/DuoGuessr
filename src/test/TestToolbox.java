package test;

import static org.junit.Assert.*;
import org.junit.jupiter.api.*;

import main.ToolBox;

public class TestToolbox {

    @Test
    public void testStringToBoolean() {
        // a complleter + mettre les méthodes de toolbox en public ?!
        assertTrue(ToolBox.stringToBoolean("True"));
        assertFalse(ToolBox.stringToBoolean("False"));
    }

    @Test
    public void testIsAmong() {
        // a completer
        assertTrue();
        assertFalse();
    }
}



