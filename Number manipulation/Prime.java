import java.util.*;

public class Prime {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int t = scn.nextInt();   // kitne test cases hain

        for (int i = 0; i < t; i++) {
            int n = scn.nextInt();  // number input
            int count = 0;

            // divisor check
            for (int div = 1; div <= n; div++) {
                if (n % div == 0) {
                    count++;
                }
            }

            // result print karo har number ke liye
            if (count == 2) {
                System.out.println("prime");
            } else {
                System.out.println("not prime");
            }
        }
        scn.close();
    }
}
