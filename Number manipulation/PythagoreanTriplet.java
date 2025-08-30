import java.util.*;

public class PythagoreanTriplet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        
        // Sort karenge taaki sabse bada number last mein ho (c)
        int max = Math.max(a, Math.max(b, c));
        int x, y, z;

        if(max == a) {
            x = b;
            y = c;
            z = a;
        } else if(max == b) {
            x = a;
            y = c;
            z = b;
        } else {
            x = a;
            y = b;
            z = c;
        }
        
        // Pythagoras condition check
        if(z * z == x * x + y * y) {
            System.out.println("Yes, it is a Pythagorean Triplet.");
        } else {
            System.out.println("No, it is not a Pythagorean Triplet.");
        }
    }
}
