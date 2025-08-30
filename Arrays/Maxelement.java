public class Maxelement {
    public static void main(String[] args) {
        int arr[]={3,7,8,45,78,0,23};   // Array with some integers

        int max = arr[0];               // Assume first element is maximum initially

        // Loop through the array
        for(int i=0; i<arr.length; i++){
            if(arr[i] > max)            // Agar current element max se bada hai
                max = arr[i];           // to max ko update kar do
        }

        System.out.println(max);        // Final max print karo
    }
}
