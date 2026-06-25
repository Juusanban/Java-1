public class Student {
    private int id;
    private String name;
    private int japaneseScore;
    private int mathScore;
    private int englishScore;

    public Student(int id, String name, int japaneseScore, int mathScore, int englishScore) {
        this.id = id;
        this.name = name;
        this.japaneseScore = japaneseScore;
        this.mathScore = mathScore;
        this.englishScore = englishScore;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getJapaneseScore() {
        return japaneseScore;
    }

    public int getMathScore() {
        return mathScore;
    }

    public int getEnglishScore() {
        return englishScore;
    }

    public void setScores(int japaneseScore, int mathScore, int englishScore) {
        this.japaneseScore = japaneseScore;
        this.mathScore = mathScore;
        this.englishScore = englishScore;
    }

    public int getTotalScore() {
        return japaneseScore + mathScore + englishScore;
    }

    public double getAverageScore() {
        return getTotalScore() / 3.0;
    }

    public char getGrade() {
        double average = getAverageScore();

        if (average >= 80) {
            return 'A';
        } else if (average >= 70) {
            return 'B';
        } else if (average >= 60) {
            return 'C';
        } else {
            return 'D';
        }
    }

    public void printInfo() {
        System.out.println("ID: " + id);
        System.out.println("名前: " + name);
        System.out.println("国語: " + japaneseScore);
        System.out.println("数学: " + mathScore);
        System.out.println("英語: " + englishScore);
        System.out.println("合計: " + getTotalScore());
        System.out.println("平均: " + getAverageScore());
        System.out.println("評価: " + getGrade());
    }
}