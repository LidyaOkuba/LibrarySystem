package com.Library.LibrarySystem.Controller;

import com.Library.LibrarySystem.Model.Book;
import com.Library.LibrarySystem.Services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/books")
public class BookController {
    @Autowired
    public BookService bookService;
    @GetMapping
    public ResponseEntity<?> getAllBooks() {
     try{
         List<Book> books = bookService.getAllBooks();
         return ResponseEntity.ok(books);
     }catch(Exception e) {
        
        return new ResponseEntity<>("Failed to fetch books:" + e.getMessage(), HttpStatus.BAD_REQUEST);
        
        }
    }
    @PostMapping
    public Book addBook(@RequestBody Book book){
      
            return bookService.addBook(book);
            
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updateBook(@PathVariable UUID id, @RequestBody Book newBook)
    {try {
        Book updatedBook = bookService.updateBook(id, newBook);
        return ResponseEntity.ok(updatedBook);
    }
    catch(Exception e)
    {
        return new ResponseEntity<>("Failed to update a book" + e.getMessage() , HttpStatus.BAD_REQUEST);
    }
    }
    @DeleteMapping("/{id}")
   public ResponseEntity<?> deleteBook(@PathVariable UUID id){
        try {
            bookService.deleteBook(id);
            return ResponseEntity.ok("Book deleted Successfully");
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User with id"+ id + "Not found"+ e.getMessage());
        }
    }
}
