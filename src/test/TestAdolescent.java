package test;

import static org.junit.Assert.*;

import java.time.LocalDate;
import java.util.HashMap;

import org.junit.jupiter.api.*;

import main.Adolescent;
import main.Criterion;

public class TestAdolescent {
    public Adolescent host;
    public Adolescent guest;
    
    @BeforeEach
    public void initialized() {
        HashMap<Criterion, String> criteriaHost = new HashMap<Criterion, String>();
        criteriaHost.put(Criterion.GUEST_ANIMAL_ALLERGY, "no");
        criteriaHost.put(Criterion.HOST_HAS_ANIMAL, "yes");
        criteriaHost.put(Criterion.HOBBIES, "drinking, sports");

        host = new Adolescent("Griffin", "Peter", "M", LocalDate.of(2005, 01, 31), "GE", criteriaHost);

        HashMap<Criterion, String> criteriaGuest = new HashMap<Criterion, String>();
        criteriaGuest.put(Criterion.GUEST_ANIMAL_ALLERGY, "no");
        criteriaGuest.put(Criterion.HOST_HAS_ANIMAL, "yes");
        criteriaGuest.put(Criterion.HOBBIES, "politics,culture");

        guest = new Adolescent("Hanouna", "Cyril", "M", LocalDate.of(2007, 08, 24), "FR", criteriaGuest);
    }

    @Test
    public void testIsCoherent() {
        assert
    }

    @Test
    public void testIsLogical() {

    }

    @Test
    public void testCompabilityScore() {

    }

    @Test
    public void testGenderCriteria() {

    }

    @Test
    public void testAgeCriteria() {

    }

    @Test
    public void testHobbyCriteria() {

    }

    @Test
    public void testEquals() {

    }
}
