import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Book {
    int id;
    String title;
    String author;
    boolean issued;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public String toString() {
        return id + " | " + title + " by " + author + " | " + (issued ? "Issued" : "Available");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>(List.of(
                new Book(1, "Effective Java", "Joshua Bloch"),
                new Book(2, "Clean Code", "Robert Martin"),
                new Book(3, "Head First Java", "Kathy Sierra")));

        while (true) {
            System.out.println("\n1. Add Book  2. Remove Book  3. View Books  4. Search  5. Issue  6. Return  7. Exit");
            System.out.print("Choice: ");
            if (!sc.hasNext()) break;
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("ID: ");
                int id = Integer.parseInt(sc.nextLine());
                System.out.print("Title: ");
                String title = sc.nextLine();
                System.out.print("Author: ");
                String author = sc.nextLine();
                books.add(new Book(id, title, author));
                System.out.println("Book added!");
            } else if (choice == 2) {
                System.out.print("ID to remove: ");
                int id = Integer.parseInt(sc.nextLine());
                books.removeIf(b -> b.id == id);
                System.out.println("Removed if existed.");
            } else if (choice == 3) {
                books.forEach(System.out::println);
            } else if (choice == 4) {
                System.out.print("Search title/ID: ");
                String query = sc.nextLine().toLowerCase();
                books.stream()
                        .filter(b -> b.title.toLowerCase().contains(query)
                                || String.valueOf(b.id).equals(query))
                        .forEach(System.out::println);
            } else if (choice == 5 || choice == 6) {
                System.out.print("Book ID: ");
                int id = Integer.parseInt(sc.nextLine());
                books.stream()
                        .filter(b -> b.id == id)
                        .findFirst()
                        .ifPresentOrElse(b -> {
                            b.issued = (choice == 5);
                            System.out.println(choice == 5 ? "Book issued!" : "Book returned!");
                        }, () -> System.out.println("Book not found"));
            } else {
                break;
            }
        }
        sc.close();
    }
}
