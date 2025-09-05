package com.Library.LibrarySystem.Repository;

import com.Library.LibrarySystem.Model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BookRepository extends JpaRepository<Book, UUID> {
}
