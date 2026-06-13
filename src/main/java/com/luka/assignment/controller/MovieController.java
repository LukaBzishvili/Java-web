package com.luka.assignment.controller;

import com.luka.assignment.config.AppProperties;
import com.luka.assignment.dto.MovieForm;
import com.luka.assignment.entity.Movie;
import com.luka.assignment.service.MovieService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Controller
public class MovieController {

    private static final Logger logger = LoggerFactory.getLogger(MovieController.class);

    private final MovieService movieService;
    private final AppProperties appProperties;

    public MovieController(MovieService movieService, AppProperties appProperties) {
        this.movieService = movieService;
        this.appProperties = appProperties;
    }

    @GetMapping("/movies")
    public String movies(Model model) {
        model.addAttribute("title", appProperties.getTitle());
        model.addAttribute("movies", movieService.findAll());
        return "movies";
    }

    @GetMapping("/movies/new")
    public String showMovieForm(Model model) {
        model.addAttribute("title", appProperties.getTitle());
        model.addAttribute("movieForm", new MovieForm());
        return "movie-form";
    }

    @PostMapping("/movies")
    public String createMovie(@Valid @ModelAttribute("movieForm") MovieForm movieForm,
                              BindingResult bindingResult,
                              Model model) {

        if (bindingResult.hasErrors()) {
            logger.warn("Movie form validation failed");
            model.addAttribute("title", appProperties.getTitle());
            return "movie-form";
        }

        String posterPath = "/images/default-poster.jpg";
        MultipartFile poster = movieForm.getPoster();

        if (appProperties.isAllowFileUpload() && poster != null && !poster.isEmpty()) {
            try {
                Path uploadPath = Paths.get(appProperties.getUploadDir()).toAbsolutePath().normalize();
                Files.createDirectories(uploadPath);

                String originalFilename = poster.getOriginalFilename();
                String safeFileName = System.currentTimeMillis() + "_" +
                        (originalFilename == null
                                ? "poster.jpg"
                                : Paths.get(originalFilename).getFileName().toString().replaceAll("\\s+", "_"));

                Path filePath = uploadPath.resolve(safeFileName).normalize();
                if (!filePath.startsWith(uploadPath)) {
                    throw new IOException("Invalid poster filename");
                }
                poster.transferTo(filePath.toFile());

                posterPath = "/uploads/" + safeFileName;
                logger.info("Uploaded poster saved to {}", posterPath);
            } catch (IOException e) {
                logger.error("Failed to upload poster", e);
            }
        }

        Movie movie = new Movie(
                movieForm.getName(),
                movieForm.getDescription(),
                movieForm.getRating(),
                movieForm.getGenre(),
                movieForm.getYear(),
                posterPath
        );

        movieService.save(movie);
        return "redirect:/movies";
    }
}
