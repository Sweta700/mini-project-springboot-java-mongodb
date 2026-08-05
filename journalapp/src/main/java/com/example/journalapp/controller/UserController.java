package com.example.journalapp.controller;

import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.journalapp.entity.User;
import com.example.journalapp.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<User>> getAllEntry() {
        List<User> all = userService.getAll();

        if (all != null & !all.isEmpty()) { // if data is not found in db then they return [](empty list) not null
            return ResponseEntity.ok(all);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/({id})")
    public ResponseEntity<User> getEntryById(@PathVariable ObjectId id) {
           Optional<User> user = userService.getEntryById(id);

           if(user.isPresent()) {
            return ResponseEntity.ok(user.get());
           }
           return ResponseEntity.notFound().build();
    }
    
    @PostMapping
    public ResponseEntity<User> createEntry(@Validated @RequestBody User user) {
        User saveEntry = userService.saveEntry(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(saveEntry);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteUserById(ObjectId myId) {
        boolean isDeleted = userService.deleteEntryById(myId);
        if (isDeleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateEntryById(@Validated @RequestBody User user, @PathVariable ObjectId id) {
        User userInDb = userService.getEntryById(id).orElse(null); // orElse() isliye use hota h ki optional<user> se
                                                                   // null ya user ka ob. nikal ske
        if (userInDb != null) {
            userInDb.setUserName(user.getUserName());
            userInDb.setPassword(user.getPassword());

            userService.saveEntry(userInDb);
            return ResponseEntity.ok(userInDb);
        }
        return ResponseEntity.notFound().build();
    }
}