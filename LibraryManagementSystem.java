import java.util.*;
//OOPS
//  Abstraction 
abstract class LibraryBase {
    abstract void addBook(String title);
    abstract void showBooks();
}

// Inheritance 
class Library extends LibraryBase {
    private ArrayList<String> books = new ArrayList<>(); // Encapsulation

   
    void addBook(String title) {
        books.add(title);
        System.out.println(title + " added to library.");
    }

   
    void showBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library.");
        } else {
            System.out.println("\nBooks in Library:");
            for (String b : books) {
                displayBook(b); 
            }
        }
    }

  
    void displayBook(String title) {
        System.out.println("Book Title: " + title);
    }
}


class SpecialLibrary extends Library {
    @Override                                     // Polymorphism 
    void displayBook(String title) {
        System.out.println("Special Book: " + title);
    }
}


public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryBase lib = new SpecialLibrary(); // Using abstract class reference
        int choice;

        do {
            System.out.println("\n=== Library Menu ===");
            System.out.println("1. Add Book");
            System.out.println("2. Show All Books");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter book title: ");
                    String title = sc.nextLine();
                    lib.addBook(title);
                    break;

                case 2:
                    lib.showBooks();
                    break;

                case 3:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 3);

        sc.close();
    }
}
