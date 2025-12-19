package com.samira.calculator;
import static org.junit.jupiter.api.Assertions.* ;
import org.junit.jupiter.api.Test;
public class PersonnageTest {
 @Test
    void initialisation_orientation(){
      Personnage p = new Personnage();
      assertEquals(Orientation.NORD , p.getOrientation());
 }
 @Test
    void tourner_1_fois(){
     Personnage p =new Personnage() ;
     assertEquals(Orientation.EST , p.tourner(1));
 }
    @Test
    void tourner_2_fois () {
        Personnage p = new Personnage();
        assertEquals(Orientation.SUD, p.tourner(2));
    }
    @Test
    void tourner_3_fois () {
        Personnage p = new Personnage();
        assertEquals(Orientation.OUEST, p.tourner(3));
    }
    @Test
    void tourner_4_fois () {
        Personnage p = new Personnage();
        assertEquals(Orientation.NORD, p.tourner(4));
    }
}
