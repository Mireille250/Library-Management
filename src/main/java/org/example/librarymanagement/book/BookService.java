package org.example.librarymanagement.book;

import org.example.librarymanagement.Exception.BookNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {


    @Autowired
    BookRepository bookRepository;



    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    public Book getBookByTitle(String title) {
        return bookRepository.findByTitle(title);
    }

    public Book updateBook(Long id, Book newBook) {
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id " + id));

        existingBook.setTitle(newBook.getTitle());
        existingBook.setAuthor(newBook.getAuthor());
        existingBook.setGenre(newBook.getGenre());

        return bookRepository.save(existingBook);
    }

    public void deleteBook(Long id) {
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id " + id));
        bookRepository.delete(existingBook);
    }
    public Book getBookName(String title) {
        Book book = bookRepository.findByTitle(title);
        if (book == null) {
            throw new BookNotFoundException("Book with title '" + title + "' not found");
        }
        return book;
    }


    public BookResponseDTO mapToResponseDTO(Book book) {
        BookResponseDTO dto = new BookResponseDTO();

        dto.setAuthor(book.getAuthor());
        dto.setGenre(book.getGenre());
        return dto;
    }


    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
}



