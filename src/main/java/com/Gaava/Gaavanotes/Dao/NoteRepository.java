package com.Gaava.Gaavanotes.Dao;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface NoteRepository extends MongoRepository<Note, String> {
    // Basic CRUD is inherited automatically
    //Boolean findById(String url); 
    //Note save(Note note);
    //void insert(Note note);
    // Method to check if a note with the given URL exists
    
}