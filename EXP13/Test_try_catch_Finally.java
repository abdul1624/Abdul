class Test_try_catch_Finally {

    public static void main(String args[]) {

        try {
            int data = 25 / 0;   // This will cause ArithmeticException
            System.out.println("Division Result: " + data);
        }
        catch (ArithmeticException e) {
            System.out.println(e);
        }
        // executed regardless of exception occurred or not
        finally {
            System.out.println("finally block is always executed");
        }

        System.out.println("Rest of the code...");
    }
}