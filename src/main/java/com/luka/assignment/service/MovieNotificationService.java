package com.luka.assignment.service;

import com.luka.assignment.entity.Movie;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class MovieNotificationService {

    private static final Logger logger = LoggerFactory.getLogger(MovieNotificationService.class);

    @Async
    public void notifyMovieCreated(Movie movie) {
        logger.info("Async notification: movie '{}' was created", movie.getName());
    }
}
