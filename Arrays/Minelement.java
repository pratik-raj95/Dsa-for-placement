

public class Minelement {
    public static void main(String[] args) {
        int arr[]={3,6,8,2,0,1};
        int min=arr[0];
        for(int i=0; i<arr.length; i++){
           if(arr[i] < min)            // Agar current element min se bada hai
                min = arr[i];           // to min ko update kar do
        }

        System.out.println(min);        // Final min print karo
    }
}
