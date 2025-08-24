package uzum.stage2;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

class Library {
    private final Map<Integer, Book> books = new HashMap<>();
    private int nextId = 1;

    public void addBook(String title) {
        Book book = new Book(nextId++, title);
        books.put(book.id, book);
    }

    public Collection<Book> getAllBooks() {
        return books.values();
    }

    public Book getBookById(int id) {
        return books.get(id);
    }

    public void deleteBook(int id) {
        books.remove(id);
    }
}
