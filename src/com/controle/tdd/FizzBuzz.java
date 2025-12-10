package com.controle.tdd;

public class FizzBuzz {




        public static String de(int nombre) {
            // Vérifier si le nombre est divisible par 3 ET par 5
            if (nombre % 3 == 0 && nombre % 5 == 0) {
                return "FizzBuzz";
            }
            // Vérifier si le nombre est divisible par 3
            else if (nombre % 3 == 0) {
                return "Fizz";
            }
            // Vérifier si le nombre est divisible par 5
            else if (nombre % 5 == 0) {
                return "Buzz";
            }
            // Sinon retourner le nombre sous forme de chaîne
            else {
                return String.valueOf(nombre);
            }
        }
    }


