package com.luka.assignment.service;

import com.luka.assignment.entity.Movie;
import com.luka.assignment.repository.MovieRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    private static final Logger logger = LoggerFactory.getLogger(MovieService.class);

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public List<Movie> findAll() {
        logger.debug("Fetching all movies");
        return movieRepository.findAll();
    }

    public Optional<Movie> findById(Long id) {
        logger.debug("Fetching movie by id: {}", id);
        return movieRepository.findById(id);
    }

    public Movie save(Movie movie) {
        logger.info("Saving movie: {}", movie.getName());
        return movieRepository.save(movie);
    }
}