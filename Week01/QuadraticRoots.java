import java.util.Scanner;

public class QuadraticRoots {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a, b, c: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        double D = b*b - 4*a*c;
        System.out.println("Discriminant D = " + D);
        if (a == 0) {
            System.out.println("Not a quadratic equation (a=0).");
        } else if (D > 0) {
            double r1 = (-b + Math.sqrt(D)) / (2*a);
            double r2 = (-b - Math.sqrt(D)) / (2*a);
            System.out.println("Two real roots: " + r1 + " and " + r2);
        } else if (D == 0) {
            double r = -b / (2*a);
            System.out.println("One real root: " + r);
        } else {
            double real = -b / (2*a);
            double imag = Math.sqrt(-D) / (2*a);
            System.out.println("Complex roots: " + real + " + " + imag + "i, " + real + " - " + imag + "i");
        }
        sc.close();
    }
}
