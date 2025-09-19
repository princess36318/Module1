package Module1.hw1;

public class Book {
    private String title;
    private String author;
    private String isbn;
    private int copies;

    public Book(String title, String author, String isbn, int copies) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.copies = copies;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return copies > 0;
    }

    public void borrowBook() {
        if (copies > 0) {
            copies--;
        } else {
            System.out.println("Нет доступных экземпляров книги: " + title);
        }
    }

    public void returnBook() {
        copies++;
    }

    @Override
    public String toString() {
        return title + " (" + author + "), ISBN: " + isbn + ", экземпляров: " + copies;
    }
}
