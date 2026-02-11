package com.Gaava.Gaavanotes.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Gaava.Gaavanotes.Service.NoteService;

@RestController
public class NoteController {
    @Autowired
    private NoteService noteService;
    @GetMapping("/")
    public String home() {
        return "Welcome to Gaava Notes!";
    }
    @PostMapping("/")
    public String fetchURL(@RequestBody String url) {
        String newurl = noteService.fetchURL(url);
        if (newurl != null && !newurl.isEmpty()) {
            return "Redirecting to: " + newurl;
        }
        return "Failed to create note.";
    }

    @GetMapping("/{url}")
    public String getNote(@PathVariable String url) {
        return noteService.getNoteByUrl(url);
    }
    @PostMapping("/{url}")
    public String updateNote(@PathVariable String url, @RequestBody String text) {
        String result = noteService.updateNote(url, text);
        return result;
    }
    
}