package com.controle.tdd;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
public class FuzzBuzzTest {
    @Test
    void retourne_nombre_si_non_divisible() {
        assertEquals("1", FuzzBuzz.de(1));
    }

    @Test
    void retourne_fizz_si_divisible_par_3() {
        assertEquals("Fizz", FuzzBuzz.de(3));
    }

    @Test
    void retourne_buzz_si_divisible_par_5() {
        assertEquals("Buzz", FuzzBuzz.de(5));
    }

    @Test
    void retourne_fizzbuzz_si_divisible_par_3_et_5() {
        assertEquals("FizzBuzz", FuzzBuzz.de(15));
    }
}
