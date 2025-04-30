package test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.beans.Transient;
import java.time.LocalDate;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;

import main.Adolescent;

public class AdolescentTest {
    @BeforeEach
    public void initialized() {
        Adolescent firstHost = new Adolescent("Griffin", "Peter", "M", LocalDate.of(2005, 01, 31), "Mexico", null);
        Adolescent firstGuest = new Adolescent(null, null, null, null, null, null);
    }

    @Test
    public void testInitialization() {
        // 
    }

    @Test
    public void testIsCoherent() {
        //
    }

    @Test
    public void testIsLogical() {
        assertFalse(firstHost.isLogical());
        assertTrue(firstGuest.isLogical());
    }

    @Test
    public void testCompatipilityScore() {

    }

    @Test
    public void testIsFrench() {
        assertFalse(firstHost.isFrench());
        assertTrue(firstGuest.isFrench());
    }
}
