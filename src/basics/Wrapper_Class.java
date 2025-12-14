package basics;
import java.util.*;

public class Wrapper_Class {
    // Wrapper class value (autoboxing)

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Integer: ");
        Integer num = sc.nextInt();                 // autoboxing

        System.out.print("Enter a Double: ");
        Double price = sc.nextDouble();

        System.out.println("Entered values are " + num +" and "+ price);
    }

}
