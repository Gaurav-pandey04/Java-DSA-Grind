package basics;
import java.math.*;

public class BigIntegerDecimal {
    // BigInteger and BigDecimal are used to store numbers greater than long

    public static void main(String[] args) {
        BigInteger a = new BigInteger("123456789012345678901234567890");
        BigInteger b = new BigInteger("98765432109876543210");

        BigDecimal x = new BigDecimal("0.1");
        BigDecimal y = new BigDecimal("0.2");

        System.out.println("BigInteger:" + a.add(b));
        System.out.println("BigInteger:" + a.multiply(b));

        System.out.println("BigDecimal:" + x.add(y));
        System.out.println("BigDecimal:" + x.multiply(y));
    }
}
