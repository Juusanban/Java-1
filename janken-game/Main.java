import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Janken Game ===");
        System.out.print("名前を入力してください: ");
        String playerName = scanner.nextLine();

        JankenGame game = new JankenGame(playerName);
        game.start();

        scanner.close();
    }
}