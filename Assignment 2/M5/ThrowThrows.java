public class ThrowThrows {
    public static void main(String[] args) {
        int numerator = 10;
        int denominator = 0;

        try {
            // Code that might throw an exception
            int result = numerator / denominator;
            System.out.println("Result: " + result);
        } 
        catch (ArithmeticException e) {
            // Code that runs only if an ArithmeticException occurs
            System.out.println("Error: Cannot divide by zero");
        } 
        finally {
            // Code that ALWAYS runs, no matter what
            System.out.println("Cleaning up... Division attempt finished.");
        }

        System.out.println("Program continues safely...");
    }
}