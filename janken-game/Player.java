public class Player {
    private String name;
    private int winCount;

    public Player(String name) {
        this.name = name;
        this.winCount = 0;
    }

    public String getName() {
        return name;
    }

    public int getWinCount() {
        return winCount;
    }

    public void addWin() {
        winCount++;
    }

    public void showStatus() {
        System.out.println(name + " の勝利数: " + winCount);
    }
}