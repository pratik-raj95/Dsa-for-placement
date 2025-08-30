import java.util.*;

public class BenjaminBulbs {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();   // total bulbs

        // Sirf perfect squares print karne hai
        for (int i = 1; i * i <= n; i++) {
            System.out.println(i * i); // bulb number jo ON rahenge
        }
    }
}
