/**
 * Performs subtraction of two numbers. This class implements the BinaryOperation interface.
 * 
 * @author Neo Chen Yue
 * @version 1.1 17 Sep 2025
 */
public class Subtraction implements BinaryOperation {

    /**
     * Applies the subtraction operation to the given arguments.
     * 
     * @param a The left side of the operation.
     * @param b The right side of the operation.
     * @return The difference of a and b.
     */
    @Override
    public double apply(double a, double b) {
        return a - b;
    }
}