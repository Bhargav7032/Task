package com.ciq.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ciq.entity.Movies;
import com.ciq.repositroy.MoviesRepositroy;

@Service
public class MoviesServiceImpl  implements MoviesService{
	
	@Autowired
    private MoviesRepositroy moviesRepositroy;

    @Override
    public void save(Movies movies) {
        moviesRepositroy.save(movies);
    }

    @Override
    public void update(Movies movies) {
        moviesRepositroy.save(movies);
    }

    @Override
    public Movies findById(int mid) {
        return moviesRepositroy.findById(mid).orElse(null);
    }

    @Override
    public void delete(int mid) {
        moviesRepositroy.deleteById(mid);
    }

    @Override
    public List<Movies> findAll() {
        return moviesRepositroy.findAll();
    }

//    @Override
//    public List<Movies> searchByTitle(String title) {
//        // Using partial match (case-insensitive)
//        return moviesRepositroy.findByTitleContainingIgnoreCase(title);
//    }
    
    @Override
    public List<Movies> searchByTitle(String title) {
        return moviesRepositroy.findByTitle(title);
    }
}

