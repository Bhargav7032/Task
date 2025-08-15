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

import com.ciq.entity.TvShows;
import com.ciq.service.TvShowsService;


@RestController
@RequestMapping("/shows")
public class TvShowsController {
	
	 @Autowired
	    private TvShowsService tvshowsservice;
	
	@PostMapping
    public ResponseEntity<String> save(@RequestBody TvShows tvshows) {
		tvshowsservice.save(tvshows);
        return new ResponseEntity<>("Movie saved successfully!", HttpStatus.CREATED);
    }

    
    @PutMapping
    public ResponseEntity<String> update(@RequestBody TvShows tvshows) {
    	tvshowsservice.update(tvshows);
        return new ResponseEntity<>("Movie updated successfully!", HttpStatus.OK);
    }

   
    @GetMapping
    public ResponseEntity<List<TvShows>> findAll() {
        List<TvShows> Tvshowslist = tvshowsservice.findAll();
        return new ResponseEntity<>(Tvshowslist, HttpStatus.OK);
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id) {
    	tvshowsservice.delete(id);
        return new ResponseEntity<>("Movie deleted successfully!", HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TvShows> findById(@PathVariable Integer id) {
    	TvShows tvshows = tvshowsservice.findById(id);
        return new ResponseEntity<TvShows>(tvshows, HttpStatus.OK);
    }

    
    @GetMapping("/search/{title}")
    public ResponseEntity<List<TvShows>> searchByTitle(@PathVariable String title) {
        List<TvShows> tvshowslist = tvshowsservice.searchByTitle(title);
        return new ResponseEntity<List<TvShows>>(tvshowslist, HttpStatus.OK);
    }
}
