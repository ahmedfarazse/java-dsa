
// Array is a fixed-size collection of elements of the same data type stored in contiguous memory locations.


package Arrays;

public class ArrayBasics {
    public static void main(String[] args) {
        
        // Array Declaration

        // Method 1
        // int[] arr;


        // Method 2
        // int[] arr = new int[5];


        // Method 3
        // int[] arr = {10,20,30,40,50};


        // Access Element
        int[] arr = {10,20,30};

       System.out.println(arr[0]);
       System.out.println(arr[2]);


    //    Update Element
        arr[1] = 100;


        // Length
        System.out.println(arr.length);



        // Traversing Array
        int[] arr = {10,20,30,40};

        for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);



        // For-Each Loop
        int[] arr = {10,20,30};

        for(int num : arr){
            System.out.println(num);
}

}


    }
}
