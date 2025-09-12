package com.Library.LibrarySystem.Services;

import com.Library.LibrarySystem.Model.Book;
import com.Library.LibrarySystem.Model.LibraryUser;
import com.Library.LibrarySystem.Repository.UserRepository;
import com.Library.LibrarySystem.kafka.kafkaProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
	
	private final UserRepository userRepository;
    @Autowired
    private kafkaProducer kafkaProducer;
	
	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	public List<LibraryUser> getData() {
		return userRepository.findAll();
	}
	public LibraryUser addUser(LibraryUser user) {
		LibraryUser saved =userRepository.save(user);
        kafkaProducer.sendMessage("User added:" + saved.getId());
        return userRepository.save(user);
	}
	
	public LibraryUser updateUser(Long id, LibraryUser updatedUser) {
		LibraryUser existingUser = userRepository.findById(id).orElseThrow(()->new RuntimeException("User by id" +id+ " not found"));
		
		existingUser.setFirstName(updatedUser.getFirstName());
		existingUser.setLastName(updatedUser.getLastName());
		existingUser.setPhoneNumber(updatedUser.getPhoneNumber());
		existingUser.setEmail(updatedUser.getEmail());
		return userRepository.save(existingUser);
		
		
	}
	
	public void deleteUser(Long id) {
	LibraryUser user= userRepository.findById(id).orElseThrow(()->new RuntimeException("User with id"+ id +"Not found"));
	userRepository.delete(user);
	
	}
}
