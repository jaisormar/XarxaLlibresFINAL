<<<<<<< HEAD
package org.example.appxarxaacabada;

import org.example.appxarxaacabada.models.Book;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BookService {

    private final List<Book> books = new ArrayList<>();

    public BookService() {

    }

    public void addBook(Book book) { books.add(book); }

    public List<Book> getAllBooks() { return new ArrayList<>(books); }

    public List<Book> searchBooks(String query) {
        String q = query.toLowerCase();
        return books.stream()
                .filter(b ->
                        b.getIsbn().toLowerCase().contains(q) ||
                                b.getTitle().toLowerCase().contains(q) ||
                                b.getCursoNombre().toLowerCase().contains(q) ||
                                b.getAsignaturaNombre().toLowerCase().contains(q)
                )
                .collect(Collectors.toList());
    }

    public boolean removeBookByIsbn(String isbn) {
        return books.removeIf(b -> b.getIsbn().equalsIgnoreCase(isbn));
    }

    public void clearAll() { books.clear(); }
}
=======
package org.example.appxarxaacabada;

import org.example.appxarxaacabada.models.Book;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BookService {

    private final List<Book> books = new ArrayList<>();

    public BookService() {

    }

    public void addBook(Book book) { books.add(book); }

    public List<Book> getAllBooks() { return new ArrayList<>(books); }

    public List<Book> searchBooks(String query) {
        String q = query.toLowerCase();
        return books.stream()
                .filter(b ->
                        b.getIsbn().toLowerCase().contains(q) ||
                                b.getTitle().toLowerCase().contains(q) ||
                                b.getCursoNombre().toLowerCase().contains(q) ||
                                b.getAsignaturaNombre().toLowerCase().contains(q)
                )
                .collect(Collectors.toList());
    }

    public boolean removeBookByIsbn(String isbn) {
        return books.removeIf(b -> b.getIsbn().equalsIgnoreCase(isbn));
    }

    public void clearAll() { books.clear(); }
}
>>>>>>> 94b30d6 (Proyecto Android dentro del repo)
