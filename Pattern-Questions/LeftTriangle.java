
import java.util.*;

public class LeftTriangle {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();   // input number of rows

        for(int i = n; i >= 1; i--) {       // outer loop → rows (decreasing)
            for(int j = 1; j <= i; j++) {   // inner loop → stars
                System.out.print("*\t");
            }
            System.out.println();           // move to next line
        }
    }
}
