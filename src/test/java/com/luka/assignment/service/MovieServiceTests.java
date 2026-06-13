package com.luka.assignment.service;

import com.luka.assignment.entity.Movie;
import com.luka.assignment.repository.MovieRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MovieServiceTests {

    @Mock
    private MovieRepository movieRepository;

    @Mock
    private MovieNotificationService notificationService;

    @InjectMocks
    private MovieService movieService;

    @Test
    void findAllReturnsMoviesFromRepository() {
        Movie movie = movie("Inception");
        when(movieRepository.findAll()).thenReturn(List.of(movie));

        List<Movie> result = movieService.findAll();

        assertEquals(1, result.size());
        assertSame(movie, result.get(0));
        verify(movieRepository).findAll();
    }

    @Test
    void findByIdReturnsMatchingMovie() {
        Movie movie = movie("Interstellar");
        when(movieRepository.findById(7L)).thenReturn(Optional.of(movie));

        Optional<Movie> result = movieService.findById(7L);

        assertTrue(result.isPresent());
        assertSame(movie, result.orElseThrow());
        verify(movieRepository).findById(7L);
    }

    @Test
    void savePersistsMovieAndStartsAsyncNotification() {
        Movie movie = movie("Dune");
        when(movieRepository.save(movie)).thenReturn(movie);

        Movie result = movieService.save(movie);

        assertSame(movie, result);
        verify(movieRepository).save(movie);
        verify(notificationService).notifyMovieCreated(movie);
    }

    private Movie movie(String name) {
        return new Movie(
                name,
                "A sufficiently long movie description.",
                8.5,
                "Science Fiction",
                2024,
                "/images/default-poster.jpg"
        );
    }
}
