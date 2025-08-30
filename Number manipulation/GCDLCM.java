import java.util.*;

public class GCDLCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input do numbers
        int a = sc.nextInt();
        int b = sc.nextInt();

        // Store original numbers (LCM ke liye use hoga)
        int origA = a;
        int origB = b;

        // Step 1: Find GCD using Euclidean Algorithm
        while (b != 0) {     // jab tak remainder 0 na ho
            int rem = a % b; // remainder nikalo
            a = b;           // a ko b se replace karo
            b = rem;         // b ko remainder se replace karo
        }

        int gcd = a; // last non-zero divisor = GCD

        // Step 2: Find LCM using formula -> (a * b) / GCD
        int lcm = (origA * origB) / gcd;

        // Output
        System.out.println("GCD = " + gcd);
        System.out.println("LCM = " + lcm);
    }
}
