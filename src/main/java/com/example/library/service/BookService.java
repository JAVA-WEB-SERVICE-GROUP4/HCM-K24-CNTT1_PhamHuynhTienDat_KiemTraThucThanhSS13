package com.example.library.service;

import com.example.library.entity.Book;
import com.example.library.exception.BookNotFoundException;
import com.example.library.repository.BookRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Lấy tất cả sách
    public List<Book> getAllBooks() {
        log.debug("Fetching all books");
        List<Book> books = bookRepository.findAll();
        log.info("Found {} books", books.size());
        return books;
    }

    // Lấy sách theo id
    public Book getBookById(Long id) {
        log.debug("Fetching book with id={}", id);
        return bookRepository.findById(id)
                .map(book -> {
                    log.info("Book found: {}", book.getTitle());
                    return book;
                })
                .orElseThrow(() -> {
                    log.error("Book with id={} not found", id);
                    return new BookNotFoundException(id);
                });
    }

    // Tạo mới sách
    public Book createBook(Book book) {
        log.debug("Creating book: {}", book);
        Book saved = bookRepository.save(book);
        log.info("Book created successfully with id={}", saved.getId());
        return saved;
    }

    // Cập nhật toàn bộ thông tin sách (PUT)
    public Book updateBook(Long id, Book bookDetails) {
        log.debug("Updating book id={} with details={}", id, bookDetails);
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Book with id={} not found for update", id);
                    return new BookNotFoundException(id);
                });
        book.setTitle(bookDetails.getTitle());
        book.setAuthor(bookDetails.getAuthor());
        book.setCategory(bookDetails.getCategory());
        book.setQuantity(bookDetails.getQuantity());
        Book updated = bookRepository.save(book);
        log.info("Book updated successfully id={}", updated.getId());
        return updated;
    }

    // Cập nhật một phần thông tin sách (PATCH)
    public Book patchBook(Long id, Book bookDetails) {
        log.debug("Patching book id={} with details={}", id, bookDetails);
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Book with id={} not found for patch", id);
                    return new BookNotFoundException(id);
                });
        if (bookDetails.getTitle() != null) book.setTitle(bookDetails.getTitle());
        if (bookDetails.getAuthor() != null) book.setAuthor(bookDetails.getAuthor());
        if (bookDetails.getCategory() != null) book.setCategory(bookDetails.getCategory());
        if (bookDetails.getQuantity() != null) book.setQuantity(bookDetails.getQuantity());
        Book patched = bookRepository.save(book);
        log.info("Book patched successfully id={}", patched.getId());
        return patched;
    }

    // Xóa sách
    public void deleteBook(Long id) {
        log.debug("Deleting book id={}", id);
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Book with id={} not found for delete", id);
                    return new BookNotFoundException(id);
                });
        bookRepository.delete(book);
        log.info("Book deleted successfully id={}", id);
    }
}
