import java.util.Scanner;

class Student {
    String name;
    String surname;
    int grade;

    Student(String name, String surname, int grade) {
        this.name = name;
        this.surname = surname;
        this.grade = grade;
    }

    public String toString() {
        return name + " " + surname + " " + grade;
    }
}

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            String name = sc.next();
            String surname = sc.next();
            int grade = sc.nextInt();
            students[i] = new Student(name, surname, grade);
        }
        for (Student s : students) {
            if (s.grade > 75) {
                System.out.println(s);
            }
        }
    }
}
