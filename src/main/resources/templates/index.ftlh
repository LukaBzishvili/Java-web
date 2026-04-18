<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${title}</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
<div class="container">
    <div class="movie-card">
        <h1>${title}</h1>

        <div class="movie-poster">
            <img src="/images/default-poster.jpg" alt="Movie Poster">
        </div>

        <h2>Welcome</h2>
        <p class="description">
            This is a Spring Boot movie library web application built with FreeMarker, H2 database,
            file upload, validation, logging, profiles, and REST API support.
        </p>

        <div class="actions">
            <a class="watch-btn" href="/movies">View Movies</a>
            <a class="watch-btn secondary-btn" href="/movies/new">Add Movie</a>
        </div>
    </div>
</div>
</body>
</html>