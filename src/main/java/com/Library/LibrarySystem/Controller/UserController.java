package com.Library.LibrarySystem.Controller;

import com.Library.LibrarySystem.Model.LibraryUser;
import com.Library.LibrarySystem.Services.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;


@RestController()
@RequestMapping("/user")
public class UserController {

	private static final Logger logger = LoggerFactory.getLogger(UserController.class);
	private final UserService userService;
	public UserController(UserService userService)
	{
		this.userService = userService;
	}
	
	@GetMapping
	public ResponseEntity<?> getUser() {
		try {
			List<LibraryUser> user = userService.getData();
			return ResponseEntity.ok(user);
		}
		catch(Exception e)
		{    logger.error("Error fetching users", e);
			return new ResponseEntity<>("Failed to fetch users"+ e.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}
	
	@PostMapping
	public ResponseEntity<?> addUser(@RequestBody LibraryUser user) {
		try {
			LibraryUser userAdded =  userService.addUser(user);
			return new ResponseEntity<>(userAdded, HttpStatus.CREATED);
			
		}
		catch(Exception e)
		{ logger.error("error adding user", e);
			return new ResponseEntity<>("Failed to add user:"+ e.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}
	@Validated
	@PutMapping("/{id}")
	public ResponseEntity<?> updateUser(@Valid @PathVariable Long id, @RequestBody LibraryUser user) {
		try {
			 LibraryUser savedUser = userService.updateUser(id, user);
			 return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
		}
		catch(NoSuchElementException e)
		{   logger.error("User not found", e);
			return new ResponseEntity<>("User not found with id" + id, HttpStatus.NOT_FOUND);
		}
		catch(Exception e)
		{  logger.error("Error updating user", e);
			return new ResponseEntity<>("Failed to update user"+ id, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteUser(@PathVariable Long id)
	{ try {
		userService.deleteUser(id);
		return ResponseEntity.ok("User deleted successfully");
	}
	catch(Exception e)
	{  logger.error("Error deleting user", e);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Failed to delete user"+ e.getMessage());
	}
	
	}
	
}
