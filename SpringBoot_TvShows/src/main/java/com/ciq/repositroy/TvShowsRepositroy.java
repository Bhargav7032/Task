package com.ciq.repositroy;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ciq.entity.TvShows;

@Repository
public interface TvShowsRepositroy  extends JpaRepository<TvShows, Integer>{
	
     List<TvShows> findByTitle(String title);
  // List<TvShows> findByTitleContainingIgnoreCase(String title);
}
