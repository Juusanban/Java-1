import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Student[] students = {
                new Student(1001, "Tanaka", 85, 78, 92),
                new Student(1002, "Suzuki", 72, 88, 69),
                new Student(1003, "Sato", 95, 91, 89),
                new Student(1004, "Yamada", 60, 55, 70),
                new Student(1005, "Kobayashi", 78, 82, 80)
        };

        boolean running = true;

        while (running) {
            showMenu();

            int choice = readInt("番号を選択してください: ");

            switch (choice) {
                case 1:
                    showAllStudents(students);
                    break;
                case 2:
                    searchStudent(students);
                    break;
                case 3:
                    updateStudentScores(students);
                    break;
                case 4:
                    showClassAverage(students);
                    break;
                case 5:
                    showBestStudent(students);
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
        System.out.println("=== Student Score Manager ===");
        System.out.println("1. 学生一覧を表示");
        System.out.println("2. 学生IDで検索");
        System.out.println("3. 点数を変更");
        System.out.println("4. クラス平均を表示");
        System.out.println("5. 最高得点の学生を表示");
        System.out.println("0. 終了");
    }

    private static void showAllStudents(Student[] students) {
        System.out.println("=== 学生一覧 ===");

        for (int i = 0; i < students.length; i++) {
            System.out.println(
                    students[i].getId() + " / " +
                            students[i].getName() + " / 合計: " +
                            students[i].getTotalScore() + " / 平均: " +
                            students[i].getAverageScore() + " / 評価: " +
                            students[i].getGrade()
            );
        }
    }

    private static void searchStudent(Student[] students) {
        int id = readInt("検索する学生IDを入力してください: ");

        Student student = findStudentById(students, id);

        if (student == null) {
            System.out.println("学生が見つかりません。");
        } else {
            student.printInfo();
        }
    }

    private static void updateStudentScores(Student[] students) {
        int id = readInt("点数を変更する学生IDを入力してください: ");

        Student student = findStudentById(students, id);

        if (student == null) {
            System.out.println("学生が見つかりません。");
            return;
        }

        int japaneseScore = readScore("国語の点数を入力してください: ");
        int mathScore = readScore("数学の点数を入力してください: ");
        int englishScore = readScore("英語の点数を入力してください: ");

        student.setScores(japaneseScore, mathScore, englishScore);

        System.out.println("点数を変更しました。");
    }

    private static void showClassAverage(Student[] students) {
        int total = 0;

        for (int i = 0; i < students.length; i++) {
            total += students[i].getTotalScore();
        }

        double average = total / (students.length * 3.0);

        System.out.println("クラス平均: " + average);
    }

    private static void showBestStudent(Student[] students) {
        Student bestStudent = students[0];

        for (int i = 1; i < students.length; i++) {
            if (students[i].getTotalScore() > bestStudent.getTotalScore()) {
                bestStudent = students[i];
            }
        }

        System.out.println("=== 最高得点の学生 ===");
        bestStudent.printInfo();
    }

    private static Student findStudentById(Student[] students, int id) {
        for (int i = 0; i < students.length; i++) {
            if (students[i].getId() == id) {
                return students[i];
            }
        }

        return null;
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

    private static int readScore(String message) {
        while (true) {
            int score = readInt(message);

            if (score >= 0 && score <= 100) {
                return score;
            }

            System.out.println("0〜100の点数を入力してください。");
        }
    }
}