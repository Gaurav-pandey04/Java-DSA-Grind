package basics;
import java.util.StringTokenizer;

public class StringTokenizerClass {
    // Using string tokenizer for fast reading a input by dividing it into tokens.

    public static void main(String[] args) {
        String data = "10 20 30";            // default delimiter is space

        StringTokenizer st = new StringTokenizer(data);

        while (st.hasMoreTokens()){
            System.out.println(st.nextToken());
        }
    }
}
