package com.Library.LibrarySystem.Services;

import com.Library.LibrarySystem.Model.LibraryUser;
import com.Library.LibrarySystem.Repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

 private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<LibraryUser> getData() {
   return userRepository.findAll();
 }
 public String addData(LibraryUser user) {
  userRepository.save(user);
  return " Hi this is my first service";
 }
 public ResponseEntity<LibraryUser> updateUser(Long id, LibraryUser updatedUser) {
 Optional<LibraryUser> optionalUser = userRepository.findById(id);
 if(optionalUser.isEmpty()) {
 return ResponseEntity.notFound().build();
 }

        LibraryUser existingUser = optionalUser.get();
        existingUser.setFirstName(updatedUser.getFirstName());
         existingUser.setLastName(updatedUser.getLastName());
         existingUser.setPhoneNumber(updatedUser.getPhoneNumber());
         existingUser.setEmail(updatedUser.getEmail());
        LibraryUser savedUser = userRepository.save(existingUser);
         return ResponseEntity.ok(savedUser);

}
}
