package Module1.hw1;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // Добавляем книги
        Book b1 = new Book("Преступление и наказание", "Ф.М. Достоевский", "1111", 2);
        Book b2 = new Book("Война и мир", "Л.Н. Толстой", "2222", 1);
        library.addBook(b1);
        library.addBook(b2);

        // Регистрируем читателей
        Reader r1 = new Reader("Мария", 1);
        Reader r2 = new Reader("Иван", 2);
        library.registerReader(r1);
        library.registerReader(r2);

        // Выдаем книги
        library.lendBook("1111", 1);
        library.lendBook("2222", 2);

        // Пробуем взять книгу, которой нет
        library.lendBook("2222", 1);

        // Возврат книги
        library.returnBook("1111", 1);

        // Списки
        library.listBooks();
        library.listReaders();
    }
}

