package Module1.hw1;
import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<Reader> readers = new ArrayList<>();

    // Добавление книги
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Добавлена книга: " + book);
    }

    // Удаление книги
    public void removeBook(String isbn) {
        books.removeIf(book -> book.toString().contains(isbn));
        System.out.println("Книга с ISBN " + isbn + " удалена.");
    }

    // Регистрация читателя
    public void registerReader(Reader reader) {
        readers.add(reader);
        System.out.println("Зарегистрирован читатель: " + reader);
    }

    // Удаление читателя
    public void removeReader(int id) {
        readers.removeIf(reader -> reader.getId() == id);
        System.out.println("Читатель с ID " + id + " удален.");
    }

    // Выдача книги
    public void lendBook(String isbn, int readerId) {
        for (Book book : books) {
            if (book.toString().contains(isbn) && book.isAvailable()) {
                book.borrowBook();
                System.out.println("Книга " + book.getTitle() + " выдана читателю ID: " + readerId);
                return;
            }
        }
        System.out.println("Книга с ISBN " + isbn + " недоступна для выдачи.");
    }

    // Возврат книги
    public void returnBook(String isbn, int readerId) {
        for (Book book : books) {
            if (book.toString().contains(isbn)) {
                book.returnBook();
                System.out.println("Книга " + book.getTitle() + " возвращена от читателя ID: " + readerId);
                return;
            }
        }
        System.out.println("Книга с ISBN " + isbn + " не найдена.");
    }

    // Показать список книг
    public void listBooks() {
        System.out.println("📚 Книги в библиотеке:");
        for (Book book : books) {
            System.out.println(book);
        }
    }

    // Показать список читателей
    public void listReaders() {
        System.out.println("👤 Читатели библиотеки:");
        for (Reader reader : readers) {
            System.out.println(reader);
        }
    }
}
