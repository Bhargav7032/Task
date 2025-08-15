package com.ciq.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ciq.entity.Movies;
import com.ciq.service.MoviesService;

@RestController
@RequestMapping("/movies")
public class MoviesController {
	
	 @Autowired
	    private MoviesService moviesService;
	
	@PostMapping
    public ResponseEntity<String> save(@RequestBody Movies movies) {
        moviesService.save(movies);
        return new ResponseEntity<>("Movie saved successfully!", HttpStatus.CREATED);
    }

    
    @PutMapping
    public ResponseEntity<String> update(@RequestBody Movies movies) {
        moviesService.update(movies);
        return new ResponseEntity<>("Movie updated successfully!", HttpStatus.OK);
    }

   
    @GetMapping
    public ResponseEntity<List<Movies>> findAll() {
        List<Movies> moviesList = moviesService.findAll();
        return new ResponseEntity<>(moviesList, HttpStatus.OK);
    }

    
    @DeleteMapping("/{mid}")
    public ResponseEntity<String> delete(@PathVariable Integer mid) {
        moviesService.delete(mid);
        return new ResponseEntity<>("Movie deleted successfully!", HttpStatus.OK);
    }

    @GetMapping("/{mid}")
    public ResponseEntity<Movies> findById(@PathVariable Integer mid) {
        Movies movie = moviesService.findById(mid);
        return new ResponseEntity<Movies>(movie, HttpStatus.OK);
    }

 
    @GetMapping("/search/{title}")
    public ResponseEntity<List<Movies>> searchByTitle(@PathVariable String title) {
        List<Movies> moviesList = moviesService.searchByTitle(title);
        return new ResponseEntity<List<Movies>>(moviesList, HttpStatus.OK);
    }
}
