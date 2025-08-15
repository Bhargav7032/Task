package com.ciq.service;

import java.util.List;

import com.ciq.entity.TvShows;

public interface TvShowsService {
	
	
void save(TvShows tvShows);
    
 public void update(TvShows tvShows);
    
 public TvShows findById(int id);
    
 public void delete(int id);
    
 public List<TvShows> findAll();
    
 public List<TvShows> searchByTitle(String title);

}
