package Opgaver.rekursion;

public class Fibonacci {
    public static void main(String[] args) {
        System.out.println(fibonacci(10));
    }

    public static int fibonacci (int number) {
        int result = 0;
        if (number <= 1) {
            return number;
        } else {
            result = fibonacci(number - 1) + fibonacci(number - 2);
        }
        return result;
    }
}
