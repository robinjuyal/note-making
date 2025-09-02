package com.example.notemaking.controller;


import com.example.notemaking.NotemakingApplication;
import com.example.notemaking.entity.Notes;
import com.example.notemaking.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notes")
@CrossOrigin(origins = "http://localhost:3000")
public class NoteController {

    @Autowired
    private  NoteRepository noteRepository;

    @GetMapping
    public List<Notes> getAllNotes() {
        return noteRepository.findAll();
    }

    @GetMapping("/{id}")
    public Notes getNoteById(@PathVariable Long id) {
        return noteRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Notes createNote(@RequestBody Notes note) {
        return noteRepository.save(note);
    }

    @PutMapping("/{id}")
    public Notes updateNote(@PathVariable Long id, @RequestBody Notes note) {
        note.setId(id);
        return noteRepository.save(note);
    }

    @DeleteMapping("/{id}")
    public void deleteNote(@PathVariable Long id) {
        noteRepository.deleteById(id);
    }
}
