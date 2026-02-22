class MultipleCatchExample {

    public static void main(String args[]) {

        try {
            int[] array = new int[5];

            array[10] = 50; // This will throw ArrayIndexOutOfBoundsException

            int result = 10 / 0; // This will throw ArithmeticException

            System.out.println("Result: " + result);
        }

        // Catch block for arithmetic exception (e.g., division by zero)
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception caught: " + e);
        }

        // Catch block for array index out-of-bounds exception
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out of Bounds Exception caught: " + e);
        }

        // General catch block for any other exceptions
        catch (Exception e) {
            System.out.println("General Exception caught: " + e);
        }

        finally {
            System.out.println("finally block is always executed");
        }

        System.out.println("Rest of the code");
    }
}