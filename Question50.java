public class Question50 {
    public static void main(String[] args) {
        Book[] books = {
            new Book("Java Basics"),
            new Book("Data Structures"),
            new Book("Operating Systems")
        };

        System.out.println("Before borrowing:");
        for (Book book : books) {
            System.out.println(book.getTitle() + " - " + (book.isAvailable() ? "Available" : "Not available"));
        }

        System.out.println();
        books[1].borrowBook();
        System.out.println();

        System.out.println("After borrowing:");
        for (Book book : books) {
            System.out.println(book.getTitle() + " - " + (book.isAvailable() ? "Available" : "Not available"));
        }
    }
}

class Book {
    private String title;
    private boolean available;

    public Book(String title) {
        this.title = title;
        this.available = true;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }

    public void borrowBook() {
        if (available) {
            available = false;
            System.out.println("You borrowed: " + title);
        } else {
            System.out.println("Sorry, " + title + " is not available.");
        }
    }

    public void returnBook() {
        if (!available) {
            available = true;
            System.out.println("You returned: " + title);
        } else {
            System.out.println(title + " was not borrowed.");
        }
    }
}
