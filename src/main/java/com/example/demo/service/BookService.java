package com.example.demo.service;

import org.springframework.stereotype.Service;
import com.example.demo.entity.Book;
import com.example.demo.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class BookService {

    private final BookRepository bookRepo;

        // Constructor Injection
        public BookService(BookRepository bookRepo) {
            this.bookRepo = bookRepo;
        }

        public List<Book> getAllBooks() {
            return bookRepo.findAll();
        }

        public Book getBookById(Long id) {
            return bookRepo.findById(id)
                    .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
        }

        public Book addBook(Book book) {
            return bookRepo.save(book);
        }

        public Book updateBook(Long id, Book book) {
            Book existingBook = getBookById(id);

            existingBook.setName(book.getName());
            existingBook.setTitle(book.getTitle());
            existingBook.setAuthorName(book.getAuthorName());
            existingBook.setRating(book.getRating());
            existingBook.setNoOfPages(book.getNoOfPages());

            return bookRepo.save(existingBook);
        }

        public void deleteBook(Long id) {
            bookRepo.deleteById(id);
        }


}
