import java.util.Random;
import java.util.Scanner;

public class JankenGame {
    private Player player;
    private Player computer;
    private Scanner scanner;
    private Random random;

    public JankenGame(String playerName) {
        player = new Player(playerName);
        computer = new Player("Computer");
        scanner = new Scanner(System.in);
        random = new Random();
    }

    public void start() {
        System.out.println("=== Janken Game ===");
        System.out.println("先に3回勝った方が勝利です。");

        while (player.getWinCount() < 3 && computer.getWinCount() < 3) {
            showScore();

            int playerHand = readPlayerHand();
            int computerHand = random.nextInt(3) + 1;

            System.out.println(player.getName() + ": " + getHandName(playerHand));
            System.out.println(computer.getName() + ": " + getHandName(computerHand));

            int result = judge(playerHand, computerHand);

            if (result == 1) {
                System.out.println("あなたの勝ちです。");
                player.addWin();
            } else if (result == -1) {
                System.out.println("コンピューターの勝ちです。");
                computer.addWin();
            } else {
                System.out.println("あいこです。");
            }

            System.out.println();
        }

        showFinalResult();
    }

    private int readPlayerHand() {
        while (true) {
            System.out.println("手を選んでください。");
            System.out.println("1. グー");
            System.out.println("2. チョキ");
            System.out.println("3. パー");
            System.out.print("番号: ");

            if (scanner.hasNextInt()) {
                int hand = scanner.nextInt();
                scanner.nextLine();

                if (hand >= 1 && hand <= 3) {
                    return hand;
                }
            } else {
                scanner.nextLine();
            }

            System.out.println("1〜3の番号を入力してください。");
        }
    }

    private String getHandName(int hand) {
        switch (hand) {
            case 1:
                return "グー";
            case 2:
                return "チョキ";
            case 3:
                return "パー";
            default:
                return "不明";
        }
    }

    private int judge(int playerHand, int computerHand) {
        if (playerHand == computerHand) {
            return 0;
        }

        if (playerHand == 1 && computerHand == 2) {
            return 1;
        } else if (playerHand == 2 && computerHand == 3) {
            return 1;
        } else if (playerHand == 3 && computerHand == 1) {
            return 1;
        } else {
            return -1;
        }
    }

    private void showScore() {
        System.out.println("=== 現在のスコア ===");
        player.showStatus();
        computer.showStatus();
        System.out.println();
    }

    private void showFinalResult() {
        System.out.println("=== 最終結果 ===");
        player.showStatus();
        computer.showStatus();

        if (player.getWinCount() > computer.getWinCount()) {
            System.out.println(player.getName() + " の勝利です。");
        } else {
            System.out.println(computer.getName() + " の勝利です。");
        }
    }
}