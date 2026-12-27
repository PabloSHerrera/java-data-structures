import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class MyCalculatorTest {

    @BeforeEach
    void setUp() {
    }

    @Test
    void calculate() {
        String op = "12*4+3+";
        String[] chars = op.split("");
        ArrayList<String> expression = new ArrayList<>(Arrays.asList(chars));

        ArrayList<Double> numbers = new ArrayList<>();
        ArrayList<String> operators = new ArrayList<>();

        for (String s : expression) {
            try {
                Double num = Double.parseDouble(s);
                numbers.add(num);
            } catch (NumberFormatException e) {
                operators.add(s);
            }
        }
        double result = numbers.get(0);
        assertEquals(1.0,result);
    }
}