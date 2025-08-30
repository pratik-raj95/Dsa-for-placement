public class PassingArraytomethod {
    public static void main(String[] args){
        int x[]={10,3,5,67};   // array ban gaya: [10, 3, 5, 67]
        change(x);             // method call
        System.out.println(x[2]); // yahan pe x[2] print hoga
    }

    public static void change(int x[]) {
        x[2] = 20;             // array ke index 2 par value update kar di (5 → 20)
    }
}
