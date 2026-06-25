public class RecursionExamples {
    public static int factorial(int number) {
        if (number < 0) {
            return -1;
        }

        if (number == 0 || number == 1) {
            return 1;
        }

        return number * factorial(number - 1);
    }

    public static int fibonacci(int number) {
        if (number < 0) {
            return -1;
        }

        if (number == 0) {
            return 0;
        }

        if (number == 1) {
            return 1;
        }

        return fibonacci(number - 1) + fibonacci(number - 2);
    }

    public static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);

        if (b == 0) {
            return a;
        }

        return gcd(b, a % b);
    }
}