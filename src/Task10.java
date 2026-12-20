import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

class Book {
    String title, author;
    int year;

    Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String toString() {
        return title + " " + author + " " + year;
    }
}

public class Task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        List<Book> books = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String[] p = sc.nextLine().trim().split(" ");
            // последнее слово — год
            int year = Integer.parseInt(p[p.length - 1]);
            // предпоследнее — автор
            String author = p[p.length - 2];
            // всё остальное — название
            String title = String.join(" ", Arrays.copyOfRange(p, 0, p.length - 2));
            books.add(new Book(title, author, year));
        }
        for (Book b : books) {
            if (b.year > 2000) {
                System.out.println(b);
            }
        }
    }
}
