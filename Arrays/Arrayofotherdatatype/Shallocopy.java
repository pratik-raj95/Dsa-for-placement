import java.util.Arrays;   // ye import zaroori hai

public class Shallocopy {
    public static void main(String[] args) {
        int arr[] = {10, 78, 45, 89};

        // Shallow copy
        int x[] = arr;   // x aur arr dono same array ko point karte hain
        x[0] = 100;      // isse arr[0] bhi change ho jayega

        // Deep copy
        int[] y = Arrays.copyOf(arr, arr.length);  // ek naya array banega
        y[0] = 100;       // y ke first element ko change karne se arr par effect nahi hoga

        System.out.println(y[0]);   // y ka 0th element
        System.out.println(arr[0]); // arr ka 0th element
    }
}
