package com.ciq.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ciq.entity.TvShows;
import com.ciq.repositroy.TvShowsRepositroy;

@Service
public class TvShowsServiceImpl  implements TvShowsService{
	
	@Autowired
    private TvShowsRepositroy tvshowsrepositroy;

    @Override
    public void save(TvShows tvshows) {
        tvshowsrepositroy.save(tvshows);
    }

    @Override
    public void update(TvShows tvshows) {
        tvshowsrepositroy.save(tvshows);
    }

    @Override
    public TvShows findById(int id) {
        return tvshowsrepositroy.findById(id).orElse(null);
    }

    @Override
    public void delete(int id) {
        tvshowsrepositroy.deleteById(id);
    }

    @Override
    public List<TvShows> findAll() {
        return tvshowsrepositroy.findAll();
    }

//    @Override
//    public List<TvShows> searchByTitle(String title) {
//        // Using partial match (case-insensitive)
//        return tvshowsrepositroy.findByTitleContainingIgnoreCase(title);
//    }
    
    @Override
    public List<TvShows> searchByTitle(String title) {
        return tvshowsrepositroy.findByTitle(title);
    }
}

