package com.redis.controller;

import com.redis.entity.Note;
import com.redis.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class NoteController {

    @Autowired
    private NoteService noteService;

    //create
    @PostMapping("/create")
    public ResponseEntity<Note> createBote(@RequestBody Note note){
        return new ResponseEntity<>( noteService.createNote(note), HttpStatus.CREATED);
    }

    //get all
    @GetMapping("/notes")
    public ResponseEntity<List<Note>> getAll(){
        return new ResponseEntity<>(noteService.getAll(), HttpStatus.OK);
    }

    //get by ID
    @GetMapping("/{noteId}")
    public ResponseEntity<Note> getById(@PathVariable String noteId){
        return new ResponseEntity<>(noteService.getById(noteId), HttpStatus.FOUND);
    }

    //delete
    @DeleteMapping("/{noteId}")
    @ResponseStatus(HttpStatus.OK)
    public void deleteNote(@PathVariable String noteId){
        noteService.deleteNote(noteId);
    }
}
