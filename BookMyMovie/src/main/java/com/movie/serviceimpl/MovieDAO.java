package com.movie.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.movie.entity.Movie;
import com.movie.repo.MovieRepository;
import com.movie.service.MovieService;

@Service
public class MovieDAO implements MovieService{
	
	@Autowired
	private MovieRepository mr;
	
	@Autowired
	private TicketDAO tdao;

	@Override
	public void addNewMovie(Movie m) {
		mr.save(m);
	}
	
	@Override
	public void checkAllMovie() {
		List<Movie> list = (List<Movie>) mr.findAll();
		for(Movie m : list) {
			if(m.getTickets()>0) {
				System.out.println("[Movie Name: "+m.getName() +", Available tickets: " +m.getTickets()+" "  +" ]");
			}
		}
	}


	@Override
	public void checkMovieByNameAndCount(String name, int num){
		Optional<Movie> m = mr.findById(name.trim());
		if(m.get().getName()!=null&&m.get().getTickets()>=num) {
			tdao.bookTicket(name, num);
		}
		else {
			System.out.println("Invalid selection");
			throw new IllegalArgumentException("Movie not found or insufficient tickets");
		}
	}

	
	@Override
	public void updateMovie(String moviename, int num) {
		Optional<Movie> m =  mr.findById(moviename);
		int previous = m.get().getTickets();
		
		m.get().setTickets(previous-num);
		
		mr.save(m.get());
	}
}







