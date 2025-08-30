import java.util.*;

public class Rotateno {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        // Input: number and k (no. of rotations)
        int n = scn.nextInt();  // number
        int k = scn.nextInt();  // rotation count

        // Step 1: Count number of digits (nod)
        int temp = n;
        int nod = 0; // nod = number of digits
        while (temp > 0) {
            temp = temp / 10;
            nod++;
        }

        // Step 2: Normalize k (because rotating nod times = original number)
        k = k % nod;   // handle if k > nod
        if (k < 0) {   // if k is negative, convert to equivalent positive rotation
            k = k + nod;
        }

        // Step 3: Find divisor and multiplier for splitting number
        int div = 1;   // divisor (to cut last k digits)
        int mult = 1;  // multiplier (to shift digits to front)

        for (int i = 1; i <= nod; i++) {
            if (i <= k) {
                div = div * 10;   // for last k digits
            } else {
                mult = mult * 10; // for remaining digits
            }
        }

        // Step 4: Split number into two parts
        int q = n / div;   // quotient → first part of number
        int r = n % div;   // remainder → last k digits

        // Step 5: Rotate = remainder * multiplier + quotient
        int ans = r * mult + q;

        // Step 6: Print result
        System.out.println(ans);
    }
}
