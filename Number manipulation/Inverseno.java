import java.util.*; // ✅ Scanner class ko use karne ke liye import kiya

public class Inverseno {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in); // ✅ User input lene ke liye Scanner object
        int n = scn.nextInt(); // ✅ User se ek integer input lena (jaise 426135)

        int inv = 0; // ✅ Inverse number store karne ke liye variable
        int op = 1;  // ✅ Original position tracker (1-based index, left to right)

        // Jab tak number ke saare digits process na ho jaye tab tak loop chalega
        while (n != 0) {
            int od = n % 10;   // ✅ Last digit nikalna (Original Digit)
            int id = op;       // ✅ Original Position (op ko ID bana diya)
            int ip = od;       // ✅ Original Digit ko Inverse Position banaya

            // ✅ Inverse banane ka formula:
            // inv = inv + (Original Position * 10^(Inverse Position - 1))
            inv = inv + id * (int) Math.pow(10, ip - 1);

            n = n / 10;   // ✅ Last digit hata diya (next digit ke liye)
            op++;         // ✅ Position count ek se badha diya
        }

        System.out.println(inv); // ✅ Inverse number print karna
    }
}

// Example Dry Run 📝

// Input: 426135

// Digit 5, position 1 → inverse में position 5 पर digit 1 जाएगा → 000010

// Digit 3, position 2 → position 3 पर digit 2 जाएगा → 002010

// Digit 1, position 3 → position 1 पर digit 3 जाएगा → 302010

// Digit 6, position 4 → position 6 पर digit 4 जाएगा → 302014

// Digit 2, position 5 → position 2 पर digit 5 जाएगा → 352014

// Digit 4, position 6 → position 4 पर digit 6 जाएगा → 352614

// ✅ Output → 352614
