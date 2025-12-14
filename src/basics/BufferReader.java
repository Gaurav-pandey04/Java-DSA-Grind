package basics;
import java.io.*;

public class BufferReader {
    // Using BufferReader to increase the Reading capacity

    public static void main(String[] args) {
        try {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(System.in));

            System.out.print("Enter your name: ");
            String name = reader.readLine();

            System.out.print("Enter your age: ");
            int age = Integer.parseInt(reader.readLine());

            System.out.println("Name: " + name);
            System.out.println("Age: " + age);

            reader.close();
        }
        catch (IOException e){
            System.out.println("An Errored occured: "+ e );
        }
    }
}
