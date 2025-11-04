import java.util.Scanner;

public class MultipleCatchDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter integer numerator: ");
            int a = Integer.parseInt(sc.nextLine());
            System.out.print("Enter integer denominator: ");
            int b = Integer.parseInt(sc.nextLine());
            int c = a / b;
            System.out.println("Result = " + c);
            int[] arr = new int[3];
            System.out.println(arr[5]); // will throw
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Division by zero not allowed.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index out of range.");
        } catch (Exception e) {
            System.out.println("Some other exception: " + e);
        } finally {
            sc.close();
        }
    }
}
