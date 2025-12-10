package com.controle.tdd;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class FizzBuzzTest {

    @Test
    public void testNombreNormal() {
        assertEquals("1", FizzBuzz.de(1));
        assertEquals("2", FizzBuzz.de(2));
        assertEquals("4", FizzBuzz.de(4));
    }
    @Test
    public void testFizz() {
        assertEquals("Fizz", FizzBuzz.de(3));
        assertEquals("Fizz", FizzBuzz.de(6));
        assertEquals("Fizz", FizzBuzz.de(9));
    }
    @Test
    public void testBuzz() {
        assertEquals("Buzz", FizzBuzz.de(5));
        assertEquals("Buzz", FizzBuzz.de(10));
        assertEquals("Buzz", FizzBuzz.de(20));
    }
    @Test
    public void testFizzBuzz() {
        assertEquals("FizzBuzz", FizzBuzz.de(15));
        assertEquals("FizzBuzz", FizzBuzz.de(30));
        assertEquals("FizzBuzz", FizzBuzz.de(45));
    }






    }
