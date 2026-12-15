public class Main {

    // 1. Calculating Factorial
    public static int factorial(int n) {
        // Base Case
        if (n == 0 || n == 1) {
            return 1;
        }

        // Recursive Case
        return n * factorial(n - 1);
    }

    // 2. Calculating Power of a Number
    public static int power(int base, int exponent) {
        // Base Case
        if (exponent == 0) {
            return 1;
        }

        // Recursive Case
        return base * power(base, exponent - 1);
    }

    // 3. Sum of Array Elements
    public static int sumArray(int[] arr, int n) {
        // Base Case
        if (n == 0) {
            return 0;
        }

        // Recursive Case
        return arr[n - 1] + sumArray(arr, n - 1);
    }

    // Main Method
    public static void main(String[] args) {

        // Factorial
        System.out.println("Factorial = " + factorial(5));

        // Power
        System.out.println("Power = " + power(2, 4));

        // Sum of Array
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println("Sum = " + sumArray(numbers, numbers.length));
    }
}