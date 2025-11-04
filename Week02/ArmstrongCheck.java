import java.util.Scanner;

public class ArmstrongCheck {
    static boolean isArmstrong(int n) {
        int digits = String.valueOf(Math.abs(n)).length();
        int temp = Math.abs(n);
        int sum = 0;
        while (temp > 0) {
            int d = temp % 10;
            sum += Math.pow(d, digits);
            temp /= 10;
        }
        return sum == Math.abs(n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        System.out.println(n + (isArmstrong(n) ? " is " : " is not ") + "an Armstrong number");
        sc.close();
    }
}
