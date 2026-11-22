import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.Scanner;

public class Main {

    static final int MAX = 20;
    static final int MAX_PAGES = 5;
    static final String PAGE_URL = "https://books.toscrape.com/catalogue/page-";

    static Book[] catalog = new Book[MAX];
    static int catalogCount = 0;

    static Book[] readingList = new Book[MAX];
    static int readingCount = 0;

    static Scanner scanner = new Scanner(System.in);

    static class Book {
        String title;
        String price;
        int rating;
        String url;

        Book(String title, String price, int rating, String url) {
            this.title = title;
            this.price = price;
            this.rating = rating;
            this.url = url;
        }
    }

    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1:
                    exploreBooks();
                    break;
                case 2:
                    searchBook(readText("Enter title keyword: "));
                    break;
                case 3:
                    searchBook(readText("Enter rating (1-5): "), true);
                    break;
                case 4:
                    addBook();
                    break;
                case 5:
                    viewReadingList();
                    break;
                case 6:
                    removeBook();
                    break;
                case 7:
                    displayBookDetails();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from 0 to 7.");
            }
        } while (choice != 0);
    }

    static void printMenu() {
        System.out.println();
        System.out.println("===== BOOK EXPLORER (books.toscrape.com) =====");
        System.out.println("1. Explore Books");
        System.out.println("2. Search by Title");
        System.out.println("3. Search by Rating");
        System.out.println("4. Add Book to Reading List");
        System.out.println("5. View Reading List");
        System.out.println("6. Remove Book");
        System.out.println("7. Display Book Details");
        System.out.println("0. Exit");
    }

    static Elements fetchPage(int page) throws Exception {
        Document doc = Jsoup.connect(PAGE_URL + page + ".html")
                .userAgent("Mozilla/5.0")
                .timeout(15000)
                .get();
        return doc.select("article.product_pod");
    }

    static Book parseBook(Element pod) {
        Element link = pod.selectFirst("h3 a");
        if (link == null) {
            return null;
        }
        String title = link.attr("title");
        if (title.isEmpty()) {
            title = link.text().trim();
        }
        Element priceEl = pod.selectFirst("p.price_color");
        String price = priceEl != null ? priceEl.text().replaceAll("[^0-9.]", "") : "?";
        return new Book(title, price, readRating(pod), link.absUrl("href"));
    }

    static int readRating(Element pod) {
        Element r = pod.selectFirst("p.star-rating");
        if (r == null) {
            return 0;
        }
        for (String c : r.classNames()) {
            switch (c) {
                case "One":
                    return 1;
                case "Two":
                    return 2;
                case "Three":
                    return 3;
                case "Four":
                    return 4;
                case "Five":
                    return 5;
                default:
                    break;
            }
        }
        return 0;
    }

    static void exploreBooks() {
        System.out.println("Loading books...");
        try {
            Elements pods = fetchPage(1);
            catalogCount = 0;
            for (Element pod : pods) {
                if (catalogCount == MAX) {
                    break;
                }
                Book b = parseBook(pod);
                if (b != null && !isInCatalog(b.url)) {
                    catalog[catalogCount++] = b;
                }
            }
            if (catalogCount == 0) {
                System.out.println("No books were found.");
            } else {
                printCatalog();
            }
        } catch (Exception e) {
            System.out.println("Connection error: " + e.getMessage());
        }
    }

    static void searchBook(String title) {
        searchBook(title, false);
    }

    static void searchBook(String keyword, boolean searchByRating) {
        if (keyword.isEmpty()) {
            System.out.println("Search text cannot be empty.");
            return;
        }
        int wanted = 0;
        if (searchByRating) {
            try {
                wanted = Integer.parseInt(keyword.trim());
            } catch (NumberFormatException e) {
                System.out.println("Rating must be a number from 1 to 5.");
                return;
            }
            if (wanted < 1 || wanted > 5) {
                System.out.println("Rating must be a number from 1 to 5.");
                return;
            }
        }
        System.out.println("Searching the first " + MAX_PAGES + " pages...");
        catalogCount = 0;
        try {
            for (int page = 1; page <= MAX_PAGES && catalogCount < MAX; page++) {
                Elements pods = fetchPage(page);
                for (Element pod : pods) {
                    if (catalogCount == MAX) {
                        break;
                    }
                    Book b = parseBook(pod);
                    if (b == null || isInCatalog(b.url)) {
                        continue;
                    }
                    boolean match = searchByRating
                            ? b.rating == wanted
                            : matchesAllWords(b.title, keyword);
                    if (match) {
                        catalog[catalogCount++] = b;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Connection error: " + e.getMessage());
        }
        if (catalogCount == 0) {
            System.out.println("No results found for \"" + keyword + "\".");
        } else {
            printCatalog();
        }
    }

    static void addBook() {
        if (catalogCount == 0) {
            System.out.println("No books to choose from. Use Explore or Search first.");
            return;
        }
        if (readingCount == MAX) {
            System.out.println("Your reading list is full (" + MAX + " books). Remove a book first.");
            return;
        }
        printCatalog();
        int num = readInt("Enter the book number to add: ");
        if (num < 1 || num > catalogCount) {
            System.out.println("Invalid book number.");
            return;
        }
        Book book = catalog[num - 1];
        for (int i = 0; i < readingCount; i++) {
            if (readingList[i].url.equals(book.url)) {
                System.out.println("This book is already in your reading list.");
                return;
            }
        }
        readingList[readingCount++] = book;
        System.out.println("Added: " + book.title);
    }

    static void viewReadingList() {
        if (readingCount == 0) {
            System.out.println("Your reading list is empty.");
            return;
        }
        System.out.println("----- YOUR READING LIST (" + readingCount + "/" + MAX + ") -----");
        for (int i = 0; i < readingCount; i++) {
            System.out.println((i + 1) + ". " + readingList[i].title
                    + " - GBP " + readingList[i].price
                    + " - " + readingList[i].rating + "/5");
        }
    }

    static void removeBook() {
        if (readingCount == 0) {
            System.out.println("Your reading list is empty.");
            return;
        }
        viewReadingList();
        int num = readInt("Enter the book number to remove: ");
        if (num < 1 || num > readingCount) {
            System.out.println("Invalid book number.");
            return;
        }
        String removed = readingList[num - 1].title;
        for (int i = num - 1; i < readingCount - 1; i++) {
            readingList[i] = readingList[i + 1];
        }
        readingList[readingCount - 1] = null;
        readingCount--;
        System.out.println("Removed: " + removed);
    }

    static void displayBookDetails() {
        System.out.println("1. From the last results");
        System.out.println("2. From my reading list");
        int source = readInt("Choose source: ");
        Book[] list;
        int count;
        if (source == 1) {
            list = catalog;
            count = catalogCount;
        } else if (source == 2) {
            list = readingList;
            count = readingCount;
        } else {
            System.out.println("Invalid choice.");
            return;
        }
        if (count == 0) {
            System.out.println("There are no books in that list.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + list[i].title);
        }
        int num = readInt("Enter the book number: ");
        if (num < 1 || num > count) {
            System.out.println("Invalid book number.");
            return;
        }
        Book b = list[num - 1];
        System.out.println("----- BOOK DETAILS -----");
        System.out.println("Title : " + b.title);
        System.out.println("Price : GBP " + b.price);
        System.out.println("Rating: " + b.rating + "/5");
        System.out.println("URL   : " + b.url);
    }

    static void printCatalog() {
        System.out.println("----- BOOKS (" + catalogCount + ") -----");
        for (int i = 0; i < catalogCount; i++) {
            System.out.println((i + 1) + ". " + catalog[i].title);
            System.out.println("   Price : GBP " + catalog[i].price + "   Rating: " + catalog[i].rating + "/5");
            System.out.println("   Link  : " + catalog[i].url);
        }
    }

    static boolean isInCatalog(String url) {
        for (int i = 0; i < catalogCount; i++) {
            if (catalog[i].url.equals(url)) {
                return true;
            }
        }
        return false;
    }

    static boolean matchesAllWords(String field, String keyword) {
        String lower = field.toLowerCase();
        String[] words = keyword.toLowerCase().trim().split("\\s+");
        for (String w : words) {
            if (!lower.contains(w)) {
                return false;
            }
        }
        return true;
    }

    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    static String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
