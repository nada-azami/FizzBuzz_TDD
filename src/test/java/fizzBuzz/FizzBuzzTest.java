package fizzBuzz;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;


public class FizzBuzzTest {// FizzBuzzTest.java

        @Test
        public void de_1_retourne_1() {
            assertThat(FizzBuzz.de(1)).isEqualTo("1");
        }
    }

