import java.util.*;

public class DigitofNumber {
    public static void main(String[] args){
        Scanner scn=new Scanner(System.in);   // Scanner object banaya input lene ke liye
        int n=scn.nextInt();                  // user se ek integer number input liya

        int nod=0;                            // number of digits (nod) count karne ke liye
        int temp=n;                           // temp variable me n ko copy kiya (n ko direct change nahi karna)

        // ye loop tab tak chalega jab tak temp 0 nahi ho jata
        while(temp !=0){
            temp=temp/10;                     // number ko 10 se divide karte jao
            nod++;                            // har baar ek digit count karte jao
        }

        // power function ka use karke sabse bada divisor banaya
        // example: agar n=54321, to nod=5 hoga, aur div = 10^(5-1) = 10000
        int div=(int)Math.pow(10, nod-1);

        // ab number ke har digit ko extract karne ke liye loop
        while(n!=0){
            int q=n/div;                      // current digit nikalne ke liye divide kiya
            System.out.println(q);            // digit print kiya
            n=n%div;                          // baaki number bacha (remainder)
            div=div/10;                       // divisor ko 10 se divide kar diya, agle digit ke liye
        }
    }
}
