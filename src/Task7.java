import java.util.Scanner;

class ExamStudent {
    String name;
    int mathScore, physicsScore, chemistryScore;

    ExamStudent(String name, int math, int physics, int chemistry) {
        this.name = name;
        this.mathScore = math;
        this.physicsScore = physics;
        this.chemistryScore = chemistry;
    }

    double average() {
        return (mathScore + physicsScore + chemistryScore) / 3.0;
    }

    boolean hasPassed() {
        return mathScore >= 50 && physicsScore >= 50 && chemistryScore >= 50;
    }
}

public class Task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            ExamStudent s = new ExamStudent(sc.next(), sc.nextInt(), sc.nextInt(), sc.nextInt());
            if (s.hasPassed()) {
                System.out.println(s.name + " " + s.average());
            }
        }
    }
}
