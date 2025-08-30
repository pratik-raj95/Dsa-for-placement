import java.util.*;   // Scanner class ko use karne ke liye utility package import kiya

public class ReverseNu {
    public static void main(String[] args){
        Scanner scn=new Scanner(System.in); // User se input lene ke liye Scanner object banaya

        int n=scn.nextInt();  // User se ek integer number input liya aur n me store kiya

        while(n>0){  // Jab tak n 0 se bada hai, loop chalta rahega
            int dig=n%10;    // Last digit nikalne ke liye %10 use kiya
            n=n/10;          // Number ka last digit hata diya (divide by 10)
            System.out.println(dig); // Last digit ko print kar diya
        }
    }
}
