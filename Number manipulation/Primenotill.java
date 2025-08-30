import java.util.*;

public class Primenotill {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int low = scn.nextInt();
        int high = scn.nextInt();

        for (int n = low; n <= high; n++) {   // low to high loop
            int count = 0;

            // prime check
            for (int div = 2; div * div <= n; div++) {
                if (n % div == 0) {
                    count++;
                    break;   // ek divisor milte hi break
                }
            }

            // agar count==0 aur n>=2 to prime
            if (count == 0 && n >= 2) {
                System.out.println(n);
            }
        }

        scn.close();
    }
}
