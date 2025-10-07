package com.redis.service;

import com.redis.entity.Note;
import com.redis.repositories.NoteRepo;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class NoteService {

    private NoteRepo noteRepo;

    // dependency injection
    public NoteService(NoteRepo noteRepo) {
        this.noteRepo = noteRepo;
    }

    //save
    @CachePut(value = "notes", key = "#note.noteId")
    public Note createNote(Note note){
        note.setNoteId(UUID.randomUUID().toString());
        note.setAddedDate(new Date());
        return noteRepo.save(note);
    }

    //get all
    public List<Note> getAll(){
        return noteRepo.findAll();
    }

    // get by ID
    @Cacheable(value = "notes", key = "#noteId")
    public Note getById(String noteId){
        return noteRepo.findById(noteId).orElseThrow(() ->
            new RuntimeException("Note with given id : " + noteId + " is not found" )
        );
    }

    //update
    public Note updateNote(String noteId, Note note){
        Note updateNote = noteRepo.findById(noteId).orElseThrow(() ->
                new RuntimeException("Note with given id : " + noteId + " is not found")
        );
        updateNote.setTitle(note.getTitle());
        updateNote.setContent(note.getContent());
        updateNote.setLive(note.isLive());

        return noteRepo.save(updateNote);
    }

    //delete
    @CacheEvict(value = "notes", key = "#noteId")
    public void deleteNote(String noteId){
        Note deleteNote = noteRepo.findById(noteId).orElseThrow(() ->
                new RuntimeException("Note with given id : " + noteId + " is not found")
        );

        noteRepo.delete(deleteNote);
    }
}
