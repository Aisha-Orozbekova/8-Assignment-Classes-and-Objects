import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Temperature {
    String city;
    int value;

    Temperature(String city, int value) {
        this.city = city;
        this.value = value;
    }

    int getTemperature() {
        return value;
    }

    public String toString() {
        return city + " " + value;
    }
}

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Temperature> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(new Temperature(sc.next(), sc.nextInt()));
        }
        // 1) находим максимум
        int max = list.get(0).getTemperature();
        for (Temperature t : list) {
            if (t.getTemperature() > max) {
                max = t.getTemperature();
            }
        }
        // 2) печатаем всех, у кого температура равна максимуму
        for (Temperature t : list) {
            if (t.getTemperature() == max) {
                System.out.println(t);
            }
        }
    }
}
