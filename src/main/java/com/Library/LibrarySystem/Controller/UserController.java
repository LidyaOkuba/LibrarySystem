package com.Library.LibrarySystem.Controller;

import com.Library.LibrarySystem.Model.LibraryUser;
import com.Library.LibrarySystem.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/user")
public class UserController {
    @Autowired
    UserService userService;
    @GetMapping
    public List<LibraryUser> getUser() {
    return  userService.getData();
    }
    @PostMapping
    public String addUser(@RequestBody LibraryUser user) {
    return userService.addData(user);
    }
    @PutMapping("/{id}")
    public ResponseEntity<LibraryUser> updateUser(@PathVariable Long id, @RequestBody LibraryUser user) {
    return userService.updateUser(id, user);
    }
    
}
