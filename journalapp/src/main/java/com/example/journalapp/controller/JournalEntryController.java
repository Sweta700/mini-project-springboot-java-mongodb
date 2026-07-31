package com.example.journalapp.controller;

import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.journalapp.entity.JournalEntry;
import com.example.journalapp.service.JournalEntryService;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/journal")
@RequiredArgsConstructor
public class JournalEntryController {

    private final JournalEntryService journalEntryService;

    @GetMapping
    public ResponseEntity<List<JournalEntry>> getAllEntry() {
        List<JournalEntry> all = journalEntryService.getAll();
        if (all != null && !all.isEmpty()) {
            return ResponseEntity.ok(all);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<JournalEntry> createEntry(@Validated @RequestBody JournalEntry journalEntry) {

        JournalEntry saveEntry = journalEntryService.saveEntry(journalEntry);
        return ResponseEntity.status(HttpStatus.CREATED).body(saveEntry);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<JournalEntry> getEntryById(@RequestParam ObjectId id) {
        Optional<JournalEntry> journalEntry = journalEntryService.getEntryById(id);

        if (journalEntry.isPresent()) {
            return ResponseEntity.ok(journalEntry.get());
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteJournalEntryById(@RequestParam ObjectId myId) {
        boolean isDeleted = journalEntryService.deleteEntryById(myId);
        if (isDeleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping
    public ResponseEntity<JournalEntry> UpdateEntryById(@RequestParam ObjectId myId,
            @Validated @RequestBody JournalEntry newEntry) {

        JournalEntry old = journalEntryService.getEntryById(myId).orElse(null);

        if (old != null) {
            if (newEntry.getTitle() != null && !newEntry.getTitle().isEmpty()) {
                old.setTitle(newEntry.getTitle());
            }
            if (newEntry.getContent() != null && !newEntry.getContent().isEmpty()) {
                old.setContent(newEntry.getContent());
            }
            journalEntryService.saveEntry(old);
            return ResponseEntity.ok(old);
        }
        return ResponseEntity.notFound().build();
    }
}
