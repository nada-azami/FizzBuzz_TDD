package fizzBuzz;

public class FizzBuzz {

    public static String de(int n) {
        if (n % 3 == 0) {
            return "Fizz";
        }
        if (n % 5 == 0) {
            return "Buzz";
        }
        return String.valueOf(n);  // Généralisation
    }}