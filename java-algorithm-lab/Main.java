import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            showMenu();

            int choice = readInt("番号を選択してください: ");

            switch (choice) {
                case 1:
                    calculateGcd();
                    break;
                case 2:
                    checkPrime();
                    break;
                case 3:
                    showPrimeList();
                    break;
                case 4:
                    showFibonacciList();
                    break;
                case 5:
                    NumberAlgorithms.showMultiplicationTable();
                    break;
                case 6:
                    linearSearchExample();
                    break;
                case 7:
                    binarySearchExample();
                    break;
                case 8:
                    calculateFactorial();
                    break;
                case 9:
                    calculateRecursiveFibonacci();
                    break;
                case 10:
                    calculateRecursiveGcd();
                    break;
                case 0:
                    running = false;
                    System.out.println("終了します。");
                    break;
                default:
                    System.out.println("正しい番号を入力してください。");
                    break;
            }

            System.out.println();
        }
    }

    private static void showMenu() {
        System.out.println("=== Java Algorithm Lab ===");
        System.out.println("1. 最大公約数を計算");
        System.out.println("2. 素数を判定");
        System.out.println("3. 素数一覧を表示");
        System.out.println("4. フィボナッチ数列を表示");
        System.out.println("5. 九九表を表示");
        System.out.println("6. 線形探索");
        System.out.println("7. 二分探索");
        System.out.println("8. 階乗を計算");
        System.out.println("9. 再帰でフィボナッチ数を計算");
        System.out.println("10. 再帰で最大公約数を計算");
        System.out.println("0. 終了");
    }

    private static void calculateGcd() {
        int a = readInt("1つ目の整数を入力してください: ");
        int b = readInt("2つ目の整数を入力してください: ");

        int result = NumberAlgorithms.gcd(a, b);

        System.out.println("最大公約数: " + result);
    }

    private static void checkPrime() {
        int number = readInt("整数を入力してください: ");

        if (NumberAlgorithms.isPrime(number)) {
            System.out.println(number + " は素数です。");
        } else {
            System.out.println(number + " は素数ではありません。");
        }
    }

    private static void showPrimeList() {
        int max = readInt("最大値を入力してください: ");

        if (max < 2) {
            System.out.println("2以上の整数を入力してください。");
            return;
        }

        NumberAlgorithms.showPrimeNumbers(max);
    }

    private static void showFibonacciList() {
        int count = readInt("表示する個数を入力してください: ");

        if (count <= 0) {
            System.out.println("1以上の整数を入力してください。");
            return;
        }

        NumberAlgorithms.showFibonacci(count);
    }

    private static void linearSearchExample() {
        int[] numbers = {3, 7, 12, 18, 25, 31, 42, 56};

        SearchAlgorithms.showArray(numbers);

        int target = readInt("探す数値を入力してください: ");
        int index = SearchAlgorithms.linearSearch(numbers, target);

        if (index == -1) {
            System.out.println("見つかりませんでした。");
        } else {
            System.out.println("見つかりました。位置: " + index);
        }
    }

    private static void binarySearchExample() {
        int[] numbers = {3, 7, 12, 18, 25, 31, 42, 56};

        SearchAlgorithms.showArray(numbers);

        int target = readInt("探す数値を入力してください: ");
        int index = SearchAlgorithms.binarySearch(numbers, target);

        if (index == -1) {
            System.out.println("見つかりませんでした。");
        } else {
            System.out.println("見つかりました。位置: " + index);
        }
    }

    private static void calculateFactorial() {
        int number = readInt("整数を入力してください: ");

        if (number < 0) {
            System.out.println("0以上の整数を入力してください。");
            return;
        }

        int result = RecursionExamples.factorial(number);

        System.out.println(number + " の階乗: " + result);
    }

    private static void calculateRecursiveFibonacci() {
        int number = readInt("何番目のフィボナッチ数を計算しますか: ");

        if (number < 0) {
            System.out.println("0以上の整数を入力してください。");
            return;
        }

        int result = RecursionExamples.fibonacci(number);

        System.out.println(number + " 番目のフィボナッチ数: " + result);
    }

    private static void calculateRecursiveGcd() {
        int a = readInt("1つ目の整数を入力してください: ");
        int b = readInt("2つ目の整数を入力してください: ");

        int result = RecursionExamples.gcd(a, b);

        System.out.println("最大公約数: " + result);
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);

            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            }

            System.out.println("整数を入力してください。");
            scanner.nextLine();
        }
    }
}