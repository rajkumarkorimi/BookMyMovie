package com.movie.service;

import com.movie.entity.Movie;

public interface MovieService {
	public void addNewMovie(Movie m);
	
	public void checkAllMovie();
	
	public void updateMovie(String moviename, int num);
	
	
	public void checkMovieByNameAndCount(String name, int num);
}
