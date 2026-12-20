import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class Task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Employee> list = new ArrayList<>();
        double sum = 0;
        for (int i = 0; i < n; i++) {
            Employee e = new Employee(sc.next(), sc.nextDouble());
            list.add(e);
            sum += e.salary;
        }
        double avg = sum / n;
        for (Employee e : list) {
            if (e.salary > avg) {
                System.out.println(e.name);
            }
        }
    }
}
