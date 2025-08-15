package com.ciq.service;

import java.util.List;

import com.ciq.entity.Movies;

public interface MoviesService {
	
	
void save(Movies movies);
    
 public void update(Movies movies);
    
 public Movies findById(int mid);
    
 public void delete(int mid);
    
 public List<Movies> findAll();
    
 public List<Movies> searchByTitle(String title);

}
