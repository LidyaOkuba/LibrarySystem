package com.Library.LibrarySystem.Services;

import com.Library.LibrarySystem.Model.Book;
import com.Library.LibrarySystem.Repository.BookRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BookService {
	private final BookRepository bookRepository;
	
	public BookService(BookRepository bookRepository) {
		this.bookRepository = bookRepository;
	}
	
	public List<Book>getAllBooks() {
		 return bookRepository.findAll();
		
	}
	
	public Book addBook(Book book) {
		return bookRepository.save(book);
	
	}
	
	public Book updateBook(UUID id, Book newBook) {
		 Book existingBook = bookRepository.findById(id).orElseThrow(()-> new RuntimeException("Book with the given id not found"));
		existingBook.setTitle(newBook.getTitle());
		existingBook.setAuthorName(newBook.getAuthorName());
		existingBook.setGenre(newBook.getGenre());
		existingBook.setBarcode(newBook.getBarcode());
		return bookRepository.save(existingBook);
		
	}
	public Book deleteBook(UUID id)
	{
		Book deletedBook = bookRepository.findById(id).orElseThrow(()->new RuntimeException("Book not found"));
		 bookRepository.deleteById(id);
        return deletedBook;
	}
}
