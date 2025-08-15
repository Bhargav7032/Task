package com.ciq.repositroy;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ciq.entity.Movies;

@Repository
public interface MoviesRepositroy  extends JpaRepository<Movies, Integer>{
	
     List<Movies> findByTitle(String title);
    
    
    List<Movies> findByTitleContainingIgnoreCase(String title);
}
