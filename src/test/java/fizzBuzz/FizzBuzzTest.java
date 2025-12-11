package fizzBuzz;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;


public class FizzBuzzTest {// FizzBuzzTest.java

        @Test
        public void de_1_retourne_1() {
            assertThat(FizzBuzz.de(1)).isEqualTo("1");
        }
    @Test
    public void de_3_retourne_Fizz() {
        assertThat(FizzBuzz.de(3)).isEqualTo("Fizz");
    }
    @Test
    public void de_5_retourne_Buzz() {
        assertThat(FizzBuzz.de(5)).isEqualTo("Buzz");
    }
    @Test
    public void de_15_retourne_FizzBuzz() {
        assertThat(FizzBuzz.de(15)).isEqualTo("FizzBuzz");
    }
    }

