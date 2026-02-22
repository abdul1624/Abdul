public class Multiplication {

    // Method to multiply two integers
    public int multiply(int a, int b) {
        return a * b;
    }

    // Method to multiply three integers
    public int multiply(int a, int b, int c) {
        return a * b * c;
    }

    // Method to multiply two doubles
    public double multiply(double a, double b) {
        return a * b;
    }

    // Method to multiply an integer and a double
    public double multiply(int a, double b) {
        return a * b;
    }

    // Method to multiply a double and an integer
    public double multiply(double a, int b) {
        return a * b;
    }

    public static void main(String[] args) {

        Multiplication multiplication = new Multiplication();

        // Calling the multiply method with two integers
        int result1 = multiplication.multiply(5, 3);
        System.out.println("Multiplication of two integers: " + result1);

        // Calling the multiply method with three integers
        int result2 = multiplication.multiply(2, 3, 4);
        System.out.println("Multiplication of three integers: " + result2);

        // Calling the multiply method with two doubles
        double result3 = multiplication.multiply(5.5, 4.5);
        System.out.println("Multiplication of two doubles: " + result3);

        // Calling the multiply method with an integer and a double
        double result4 = multiplication.multiply(5, 4.5);
        System.out.println("Multiplication of an integer and a double: " + result4);

        // Calling the multiply method with a double and an integer
        double result5 = multiplication.multiply(5.5, 4);
        System.out.println("Multiplication of a double and an integer: " + result5);
    }
}