package com.Library.LibrarySystem.Repository;

import com.Library.LibrarySystem.Model.LibraryUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<LibraryUser, Long> {
}
