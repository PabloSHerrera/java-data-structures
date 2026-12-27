/**
 * @author Pablo Herrera
 * @since February 1st, 2022
 * @Version 1.0
 *
 * My calculator allows to calculate some expression in postfix notation
 */

import java.util.ArrayList;

public class MyCalculator implements  Calculator{
    /**
     * Calculates the result of a postfix operation. Numbers have a single digit and spaces are ignored
     * @param operation String containing the operation to be calculated.
     * @return double calculated
     */
    @Override
    public double calculate(String operation) {
        MyStack stack = new MyStack(new ArrayList<Double>());

        for (char c : operation.toCharArray()) {
            if (Character.isWhitespace(c)) {
                continue;
            }
            //numbers wait in the stack until an operator needs them
            if (Character.isDigit(c)) {
                stack.add((double) Character.getNumericValue(c));
                continue;
            }
            if (stack.size() < 2) {
                throw new IllegalArgumentException("Invalid postfix expression: " + operation);
            }
            //the operator is applied to the last two values
            double B = (double) stack.remove();
            double A = (double) stack.remove();
            switch (c) {
                case '+': stack.add(A+B); break;
                case '-': stack.add(A-B); break;
                case '*': stack.add(A*B); break;
                case '/': stack.add(A/B); break;
                default: throw new IllegalArgumentException("Unknown operator: " + c);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid postfix expression: " + operation);
        }
        return (double) stack.remove();
    }

}
