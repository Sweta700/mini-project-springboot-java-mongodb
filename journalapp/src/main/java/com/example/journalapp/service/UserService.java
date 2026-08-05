package com.example.journalapp.service;

import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.stereotype.Component;

import com.example.journalapp.entity.User;
import com.example.journalapp.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User saveEntry(User user) {
        return userRepository.save(user);
    }

    public Optional<User> getEntryById(ObjectId id) { // Optional yha Optional<User> or Optional<null> return kr rha h
                                                      // ise direct User ke variable me store nahi kr skte that's why
                                                      // use orElse() in controller
        return userRepository.findById(id);
    }

    public List<User> getAll() { // DB me entry n milne pr empty list [] return hoti hai yaha optional ki need
                                 // nahi pdti
        return userRepository.findAll();

    }

    public boolean deleteEntryById(ObjectId myId) {
        if (userRepository.existsById(myId)) {
            userRepository.deleteById(myId);
            return true;
        }
        return false;
    }
}
