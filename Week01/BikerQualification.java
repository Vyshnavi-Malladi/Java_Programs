import java.util.Arrays;
import java.util.Scanner;

public class BikerQualification {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] speeds = new double[5];
        System.out.println("Enter speeds of 5 racers:");
        double sum = 0;
        for (int i = 0; i < 5; i++) {
            speeds[i] = sc.nextDouble();
            sum += speeds[i];
        }
        double avg = sum / 5.0;
        System.out.println("Average speed: " + avg);
        System.out.println("Qualifying racers (speed > average):");
        boolean any=false;
        for (double v : speeds) {
            if (v > avg) {
                System.out.println(v);
                any=true;
            }
        }
        if(!any) System.out.println("None");
        sc.close();
    }
}
