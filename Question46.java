public class Question46 {
    public static void main(String[] args) {
        Book book1 = new Book("Clean Code", "Robert C. Martin", 464);
        Book book2 = new Book("Effective Java", "Joshua Bloch", 412);

        book1.displayBook();
        System.out.println();
        book2.displayBook();
    }
}

class Book {
    public String title;
    public String author;
    public int pages;

    public Book(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
    }

    public void displayBook() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }
}
