package com.controle.tdd;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class FizzBuzzTest {

    @Test
    public void testNombreNormal() {
        assertEquals("1", fizzBuzz.de(1));
        assertEquals("2", fizzBuzz.de(2));
        assertEquals("4", fizzBuzz.de(4));
    }
    @Test
    public void testFizz() {
        assertEquals("Fizz", fizzBuzz.de(3));
        assertEquals("Fizz", fizzBuzz.de(6));
        assertEquals("Fizz", fizzBuzz.de(9));
    }
    @Test
    public void testBuzz() {
        assertEquals("Buzz", fizzBuzz.de(5));
        assertEquals("Buzz", fizzBuzz.de(10));
        assertEquals("Buzz", fizzBuzz.de(20));
    }
    @Test
    public void testFizzBuzz() {
        assertEquals("FizzBuzz", fizzBuzz.de(15));
        assertEquals("FizzBuzz", fizzBuzz.de(30));
        assertEquals("FizzBuzz", fizzBuzz.de(45));
    }






    }
