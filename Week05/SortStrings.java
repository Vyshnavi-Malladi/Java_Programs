import java.util.*;

public class SortStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter count: ");
        int n = sc.nextInt(); sc.nextLine();
        String[] arr = new String[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextLine();
        Arrays.sort(arr, String.CASE_INSENSITIVE_ORDER);
        System.out.println("Sorted strings:");
        for (String s : arr) System.out.println(s);
        sc.close();
    }
}
