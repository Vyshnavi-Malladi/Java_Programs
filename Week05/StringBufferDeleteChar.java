import java.util.Scanner;

public class StringBufferDeleteChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String s = sc.nextLine();
        System.out.print("Enter index to delete: ");
        int idx = sc.nextInt();
        StringBuffer sb = new StringBuffer(s);
        if (idx >= 0 && idx < sb.length()) {
            sb.deleteCharAt(idx);
            System.out.println("Result: " + sb.toString());
        } else {
            System.out.println("Invalid index");
        }
        sc.close();
    }
}
