import java.util.*;

public class PrimeFactorization {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number
        int n = sc.nextInt();

        System.out.print("Prime Factors of " + n + " = ");

        // Step 1: Handle factor 2 separately (smallest prime)
        while (n % 2 == 0) {
            System.out.print(2 + " ");
            n /= 2; // divide karke chhota karo
        }

        // Step 2: Handle odd numbers (3,5,7,...)
        for (int i = 3; i * i <= n; i += 2) { // sirf odd numbers check karo
            while (n % i == 0) {
                System.out.print(i + " ");
                n /= i; // divide karte jao
            }
        }

        // Step 3: Agar bacha hua n > 2 hai to wo bhi prime hai
        if (n > 2) {
            System.out.print(n);
        }
    }
}
