package com.luka.assignment.service;

import com.luka.assignment.entity.Movie;
import com.luka.assignment.repository.MovieRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    private static final Logger logger = LoggerFactory.getLogger(MovieService.class);

    private final MovieRepository movieRepository;
    private final MovieNotificationService notificationService;

    public MovieService(MovieRepository movieRepository, MovieNotificationService notificationService) {
        this.movieRepository = movieRepository;
        this.notificationService = notificationService;
    }

    @Cacheable("movies")
    public List<Movie> findAll() {
        logger.debug("Fetching all movies");
        return movieRepository.findAll();
    }

    public Optional<Movie> findById(Long id) {
        logger.debug("Fetching movie by id: {}", id);
        return movieRepository.findById(id);
    }

    @CacheEvict(value = "movies", allEntries = true)
    public Movie save(Movie movie) {
        logger.info("Saving movie: {}", movie.getName());
        Movie savedMovie = movieRepository.save(movie);
        notificationService.notifyMovieCreated(savedMovie);
        return savedMovie;
    }
}
