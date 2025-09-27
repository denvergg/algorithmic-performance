import java.math.BigInteger;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the n and x values");
        int n = sc.nextInt(); //number of terms to be added
        BigInteger x = sc.nextBigInteger();

        System.out.println("Brute Force result = " + bruteForce(n, x));
        System.out.println("");
        System.out.println("*******************************************************");
        System.out.println("");

        System.out.println("Repeated Squaring result = " + repeatedSquaring(n, x));
        System.out.println("");
        System.out.println("*******************************************************");
        System.out.println("");

        System.out.println("Horner's Rule result = " + hornerRule(n, x));
    }

    public static BigInteger bruteForce(int n, BigInteger x) {
        long startTime = System.nanoTime();
        BigInteger result = BigInteger.ONE;
        BigInteger temp;
        BigInteger temp2;

        for (int i = 1; i <= n; i++) {
            temp2 = x;
            if (i >= 2) {
                for (int j = 2; j <= i; j++) {
                    temp2 = (temp2.multiply(x));
                }
            }
            temp = temp2.multiply(BigInteger.valueOf(i));
            result = result.add(temp);
        }
        long endTime = System.nanoTime();
        System.out.println("duration in milliseconds = " + (endTime - startTime)/1000000);
        System.out.printf("duration in seconds = %.3f", (double) (endTime - startTime)/1000000000);
        System.out.println("");
        return result;
    }

    public static BigInteger repeatedSquaring(int n, BigInteger x) {
        long startTime = System.nanoTime();
        BigInteger result = BigInteger.ONE;
        BigInteger term;

        for (int i = 1; i <= n; i++) {
            term = BigInteger.valueOf(i).multiply(power(x, i));
            result = result.add(term);
        }
        long endTime = System.nanoTime();
        System.out.println("duration in milliseconds = " + (endTime - startTime)/1000000);
        System.out.printf("duration in seconds = %.3f", (double) (endTime - startTime)/1000000000);
        System.out.println("");
        return result;
    }

    public static BigInteger power(BigInteger base, int exponent) {
        BigInteger result;

        if (exponent == 0) {
            result = BigInteger.ONE;
        }
        else if (exponent == 1) {
            result = base;
        }
        else {
            BigInteger prod = power(base, exponent / 2);
            result = prod.multiply(prod);

            if (exponent % 2 == 1) {
                result = base.multiply(result);
            }
        }
        return result;
    }

    public static BigInteger hornerRule(int n, BigInteger x) {
        long startTime = System.nanoTime();
        BigInteger result = BigInteger.ONE;
        BigInteger temp;

        temp = x.multiply(BigInteger.valueOf(n));

        for (int i = n-1; i >= 1; i--) {
            temp = temp.add(BigInteger.valueOf(i));
            temp = temp.multiply(x);
        }
        long endTime = System.nanoTime();
        System.out.println("duration in milliseconds = " + (endTime - startTime)/1000000);
        System.out.printf("duration in seconds = %.3f", (double) (endTime - startTime)/1000000000);
        System.out.println("");
        return result.add(temp);
    }

}