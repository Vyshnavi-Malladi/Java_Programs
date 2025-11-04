class NegativeAgeException extends Exception {
    public NegativeAgeException(String msg){ super(msg); }
}
public class BuiltInAndUserDefinedException {
    static void checkAge(int age) throws NegativeAgeException {
        if (age < 0) throw new NegativeAgeException("Age cannot be negative");
        if (age < 18) throw new IllegalArgumentException("Age must be 18 or above");
    }
    public static void main(String[] args) {
        try {
            checkAge(-5);
        } catch (NegativeAgeException e) {
            System.out.println("User-defined exception caught: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Built-in exception caught: " + e.getMessage());
        }
        try {
            checkAge(10);
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            checkAge(20);
            System.out.println("Age is valid.");
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
