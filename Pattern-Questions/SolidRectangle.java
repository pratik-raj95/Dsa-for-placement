import java.util.*;
public class Solidrectangle{
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int rows=scn.nextInt();
        int columns=scn.nextInt();

        for(int i=1; i<=rows; i++){
            for(int j=1; j<=columns; j++){
                System.out.print("*\t");
            }
            System.out.println();
        }
        scn.close();

    }}
