package com.luka.assignment.init;

import com.luka.assignment.entity.Movie;
import com.luka.assignment.entity.Review;
import com.luka.assignment.service.MovieService;
import com.luka.assignment.service.ReviewService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class DataInitializer {

    @Bean
    @Profile("dev")
    CommandLineRunner initData(MovieService movieService, ReviewService reviewService) {
        return args -> {
            if (movieService.findAll().isEmpty()) {
                Movie movie = new Movie(
                        "Inception",
                        "A thief who steals corporate secrets through dream-sharing technology.",
                        8.8,
                        "Sci-Fi, Action",
                        2010,
                        "/images/default-poster.jpg"
                );

                Movie savedMovie = movieService.save(movie);

                Review review = new Review(
                        "Luka",
                        "Amazing movie with a very interesting concept.",
                        savedMovie
                );

                reviewService.save(review);
            }
        };
    }
}