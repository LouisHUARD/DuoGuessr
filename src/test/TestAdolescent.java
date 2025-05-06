package test;

import static org.junit.Assert.*;

import java.time.LocalDate;
import java.util.HashMap;

import org.junit.jupiter.api.*;

import main.Adolescent;
import main.Criterion;
import main.ToolBox;

// FINIR LES ADOLESCENTS (LES CRITERES AVEC "") PUIS FINIR LES 4 TESTS EN PRIORITEES
// FINIR LES ADOLESCENTS (LES CRITERES AVEC "") PUIS FINIR LES 4 TESTS EN PRIORITEES
// FINIR LES ADOLESCENTS (LES CRITERES AVEC "") PUIS FINIR LES 4 TESTS EN PRIORITEES
// FINIR LES ADOLESCENTS (LES CRITERES AVEC "") PUIS FINIR LES 4 TESTS EN PRIORITEES
// FINIR LES ADOLESCENTS (LES CRITERES AVEC "") PUIS FINIR LES 4 TESTS EN PRIORITEES
// FINIR LES ADOLESCENTS (LES CRITERES AVEC "") PUIS FINIR LES 4 TESTS EN PRIORITEES
// FINIR LES ADOLESCENTS (LES CRITERES AVEC "") PUIS FINIR LES 4 TESTS EN PRIORITEES
// FINIR LES ADOLESCENTS (LES CRITERES AVEC "") PUIS FINIR LES 4 TESTS EN PRIORITEES
// FINIR LES ADOLESCENTS (LES CRITERES AVEC "") PUIS FINIR LES 4 TESTS EN PRIORITEES
// FINIR LES ADOLESCENTS (LES CRITERES AVEC "") PUIS FINIR LES 4 TESTS EN PRIORITEES
// FINIR LES ADOLESCENTS (LES CRITERES AVEC "") PUIS FINIR LES 4 TESTS EN PRIORITEES
// FINIR LES ADOLESCENTS (LES CRITERES AVEC "") PUIS FINIR LES 4 TESTS EN PRIORITEES
// FINIR LES ADOLESCENTS (LES CRITERES AVEC "") PUIS FINIR LES 4 TESTS EN PRIORITEES
// FINIR LES ADOLESCENTS (LES CRITERES AVEC "") PUIS FINIR LES 4 TESTS EN PRIORITEES
// FINIR LES ADOLESCENTS (LES CRITERES AVEC "") PUIS FINIR LES 4 TESTS EN PRIORITEES
// FINIR LES ADOLESCENTS (LES CRITERES AVEC "") PUIS FINIR LES 4 TESTS EN PRIORITEES
// FINIR LES ADOLESCENTS (LES CRITERES AVEC "") PUIS FINIR LES 4 TESTS EN PRIORITEES
// FINIR LES ADOLESCENTS (LES CRITERES AVEC "") PUIS FINIR LES 4 TESTS EN PRIORITEES
// FINIR LES ADOLESCENTS (LES CRITERES AVEC "") PUIS FINIR LES 4 TESTS EN PRIORITEES
// FINIR LES ADOLESCENTS (LES CRITERES AVEC "") PUIS FINIR LES 4 TESTS EN PRIORITEES

public class TestAdolescent {
    public Adolescent hostNotCoherent1;

    public Adolescent guestNotLogical1;
    public Adolescent guestNotLogical2;
    public Adolescent guestNotCoherent2;

    public Adolescent host2;
    public Adolescent guest3;
    public Adolescent guest3equals;

    public Adolescent host3;

    
    @BeforeEach
    public void initialized() {
        HashMap<Criterion, String> criteriaHost1 = new HashMap<Criterion, String>();
        criteriaHost1.put(Criterion.GUEST_ANIMAL_ALLERGY, "no");
        criteriaHost1.put(Criterion.HOST_HAS_ANIMAL, "yes");
        criteriaHost1.put(Criterion.GUEST_FOOD, "");
        criteriaHost1.put(Criterion.HOST_FOOD, "");
        criteriaHost1.put(Criterion.HOBBIES, "drinking, sports");
        criteriaHost1.put(Criterion.GENDER, "");
        criteriaHost1.put(Criterion.PAIR_GENDER, "");
        criteriaHost1.put(Criterion.HISTORY, "");

        // non coherent à cause du gender
        hostNotCoherent1 = new Adolescent("Griffin", "Peter", "femboy", LocalDate.of(2005, 1, 31), "GE", criteriaHost1);



        HashMap<Criterion, String> criteriaGuest1 = new HashMap<Criterion, String>();
        criteriaGuest1.put(Criterion.GUEST_ANIMAL_ALLERGY, "yes");
        criteriaGuest1.put(Criterion.HOST_HAS_ANIMAL, "non");
        criteriaGuest1.put(Criterion.HOBBIES, "politics, culture");
        criteriaHost1.put(Criterion.GENDER, "");
        criteriaHost1.put(Criterion.PAIR_GENDER, "");
        criteriaHost1.put(Criterion.HISTORY, "");
        // Non logique à cause du HOST_HAS_ANIMAL
        guestNotLogical1 = new Adolescent("Hanouna", "Cyril", "male", LocalDate.of(2007, 8, 24), "FR", criteriaGuest1);

        HashMap<Criterion, String> criteriaGuest2 = new HashMap<Criterion, String>();
        criteriaGuest2.put(Criterion.GUEST_ANIMAL_ALLERGY, "yes");
        criteriaGuest2.put(Criterion.HOST_HAS_ANIMAL, "no");
        criteriaGuest2.put(Criterion.HOBBIES, "politics, culture");
        criteriaHost1.put(Criterion.GENDER, "");
        criteriaHost1.put(Criterion.PAIR_GENDER, "");
        criteriaHost1.put(Criterion.HISTORY, "");
        //Non logique à cause du GENDER
        guestNotLogical2 = new Adolescent("Hanouna", "Cyril", "M", LocalDate.of(2007, 8, 24), "FR", criteriaGuest2);



        HashMap<Criterion, String> criteriaGuest3 = new HashMap<Criterion, String>();
        criteriaGuest3.put(Criterion.GUEST_ANIMAL_ALLERGY, "yes");
        criteriaGuest3.put(Criterion.HOST_HAS_ANIMAL, "no");
        criteriaGuest3.put(Criterion.HOBBIES, "politics, culture");
        criteriaHost1.put(Criterion.GENDER, "");
        criteriaHost1.put(Criterion.PAIR_GENDER, "");
        criteriaHost1.put(Criterion.HISTORY, "");
        //Non coherent à cause du BIRTHCOUNTRY
        guestNotCoherent2 = new Adolescent("Hanouna", "Cyril", "male", LocalDate.of(2007, 8, 24), "FRE", criteriaGuest3);
        
        

        HashMap<Criterion, String> criteriaHost2 = new HashMap<Criterion, String>();
        criteriaHost2.put(Criterion.GUEST_ANIMAL_ALLERGY, "no");
        criteriaHost2.put(Criterion.HOST_HAS_ANIMAL, "no");

        criteriaHost2.put(Criterion.HOBBIES, "drawing, culture, working");
        criteriaHost1.put(Criterion.GENDER, "");
        criteriaHost1.put(Criterion.PAIR_GENDER, "");
        criteriaHost1.put(Criterion.HISTORY, "");
        //passe les test (normalement)

        host2 = new Adolescent("Hayao", "Miyazaki", "male", LocalDate.of(2006, 10, 12), "ES", criteriaHost2);




        HashMap<Criterion, String> criteriaGuest4 = new HashMap<Criterion, String>();
        criteriaGuest4.put(Criterion.GUEST_ANIMAL_ALLERGY, "yes");
        criteriaGuest4.put(Criterion.HOST_HAS_ANIMAL, "yes");
        criteriaGuest4.put(Criterion.HOBBIES, "guns, church, Elon Musk");
        criteriaHost1.put(Criterion.GENDER, "");
        criteriaHost1.put(Criterion.PAIR_GENDER, "");
        criteriaHost1.put(Criterion.HISTORY, "");
        //passe les test (normalement)

        guest3 = new Adolescent("Trump", "Donald", "other", LocalDate.of(2001, 9, 11), "IT", criteriaGuest3);



        HashMap<Criterion, String> criteriaGuest5 = new HashMap<Criterion, String>();
        criteriaGuest4.put(Criterion.GUEST_ANIMAL_ALLERGY, "yes");
        criteriaGuest4.put(Criterion.HOST_HAS_ANIMAL, "yes");
        criteriaGuest4.put(Criterion.HOBBIES, "guns, church, Elon Musk");
        criteriaHost1.put(Criterion.GENDER, "");
        criteriaHost1.put(Criterion.PAIR_GENDER, "");
        criteriaHost1.put(Criterion.HISTORY, "");
        //passe les test (normalement)

        guest3equals = new Adolescent("Trump", "Donald", "other", LocalDate.of(2001, 9, 11), "IT", criteriaGuest5);



        HashMap<Criterion, String> criteriaHost3 = new HashMap<Criterion, String>();
        criteriaHost3.put(Criterion.GUEST_ANIMAL_ALLERGY, "no");
        criteriaHost3.put(Criterion.HOST_HAS_ANIMAL, "yes");
        criteriaHost3.put(Criterion.HOBBIES, "party, culture, skydiving");
        criteriaHost1.put(Criterion.GENDER, "");
        criteriaHost1.put(Criterion.PAIR_GENDER, "");
        criteriaHost1.put(Criterion.HISTORY, "");
        //passe les test (normalement)
        host3 = new Adolescent("Gilbert", "France", "male", LocalDate.of(2006, 10, 13), "FR", criteriaHost3);

    }

    @Test
    public void testIsCoherent() {
        assertFalse(hostNotCoherent1.isCoherent());
        assertFalse(guestNotCoherent2.isCoherent());
        assertTrue(host2.isCoherent());
        assertTrue(host3.isCoherent())
    }

    @Test
    public void testIsLogical() {
        assertFalse(guestNotLogical1.logicalCriteria());
        assertFalse(guestNotLogical2.logicalCriteria());

        assertTrue(host2.logicalCriteria());
        assertTrue(guest3.logicalCriteria());
    }

    @Test
    public void testCompabilityScore() {
        assertEquals(, host2.compatibilityScore(, guest3));
        assertEquals(, guest3.compatibilityScore(, host2));
        assertEquals(, host3.compatibilityScore(, host2));   
    }

    @SuppressWarnings("deprecation")
    @Test

    // à vérifier avec louis
    public void testGenderCriteria() {
        double[][] matriceCout = ToolBox.poidsCritères;

        // 0 si pas rempli, -1 si un rempli et -2 si deux rempli (ou vide)
        assertEquals(0.0, host2.genderCriteria(matriceCout[1], host3));
        assertEquals(-1.0, host3.genderCriteria(matriceCout[1], guest3));
        assertEquals(-2.0, guest3.genderCriteria(matriceCout[1], host2));
    }

    @Test
    public void testAgeCriteria() {

    }

    @Test
    public void testHobbyCriteria() {

    }

    @Test
    public void testEquals() {
        assertFalse(host2.equals(host3));
        assertTrue(guest3.equals(guest3equals));
    }
}
