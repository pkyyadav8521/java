//public class projectLibarary {
    //3. Library Management System (Very Easy Version)
    import java.util.ArrayList;
import java.util.Scanner;

class Book {
    String title;
    String author;
    int id;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public String toString() {
        return "ID: " + id + " | Title: " + title + " | Author: " + author;
    }
}

public class projectLibarary {
    static ArrayList<Book> library = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Book Author: ");
        String author = sc.nextLine();

        library.add(new Book(id, title, author));
        System.out.println("\nBook Added Successfully!\n");
    }

    public static void searchBook() {
        System.out.print("Enter Book Title to Search: ");
        sc.nextLine();
        String searchTitle = sc.nextLine();

        boolean found = false;
        for (Book book : library) {
            if (book.title.equalsIgnoreCase(searchTitle)) {
                System.out.println("\nBook Found:");
                System.out.println(book);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("\nBook Not Found!\n");
        }
    }

    public static void displayBooks() {
        if (library.isEmpty()) {
            System.out.println("\nNo Books Available!\n");
            return;
        }

        System.out.println("\n=== List of Books ===");
        for (Book book : library) {
            System.out.println(book);
        }
        System.out.println();
    }

    public static void removeBook() {
        System.out.print("Enter Book ID to Remove: ");
        int id = sc.nextInt();

        boolean removed = false;
        for (Book book : library) {
            if (book.id == id) {
                library.remove(book);
                System.out.println("\nBook Removed Successfully!\n");
                removed = true;
                break;
            }
        }

        if (!removed) {
            System.out.println("\nBook Not Found!\n");
        }
    }

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Search Book");
            System.out.println("3. Display All Books");
            System.out.println("4. Remove Book");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    searchBook();
                    break;
                case 3:
                    displayBooks();
                    break;
                case 4:
                    removeBook();
                    break;
                case 5:
                    System.out.println("Exiting... Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice! Try Again.\n");
            }
        } while (choice != 5);
    }
}

    

