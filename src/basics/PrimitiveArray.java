package basics;
import java.util.Arrays;

public class PrimitiveArray {
    // int[] -> Primitive Array

    public static void main(String[] args) {
        // Initializing of array
        int[] arr = {5,3,7,8,1,2,9};

        // length of array
        int n = arr.length;

        // traversing the array
        for (int i = 0; i<n; i++){
            System.out.println(arr[i]);
        }

        // Arrays.sort() -> To sort the array
        Arrays.sort(arr);
        System.out.println("Sorted Array: " + Arrays.toString(arr) );

        // Array.fill() -> To fill the array with same value
        int[] newarr = new int[5];
        Arrays.fill(newarr, 7);
        System.out.println(Arrays.toString(newarr));

        //Arrays.copyof() -> Create a new array copy
        int[] original = {1, 2, 3};
        int[] copy = Arrays.copyOf(original, original.length);
        System.out.println(Arrays.toString(copy));          // extra elements get filled by default value = 0
    }
}
