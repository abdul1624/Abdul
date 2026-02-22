class NestedTryExample {

    public static void main(String args[]) {

        // Outer try block
        try {

            // Inner try block 1
            try {
                int data = 25 / 0;   // This will throw ArithmeticException
                System.out.println("Data: " + data);
            } catch (ArithmeticException e) {
                System.out.println("ArithmeticException caught: " + e);
            }

            // Inner try block 2
            try {
                int[] array = new int[5];
                array[10] = 50;   // This will throw ArrayIndexOutOfBoundsException
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("ArrayIndexOutOfBoundsException caught: " + e);
            }

            System.out.println("Other statements in the outer try block.");

        } catch (Exception e) {
            System.out.println("Exception caught in the outer try block: " + e);
        }

        System.out.println("Rest of the code");
    }
}