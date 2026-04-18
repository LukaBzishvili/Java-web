<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${title}</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
<div class="container list-page">
    <div class="movie-card wide-card">
        <h1>Movie List</h1>

        <div class="actions">
            <a class="watch-btn" href="/movies/new">Add Movie</a>
            <a class="watch-btn secondary-btn" href="/">Home</a>
        </div>

        <#if movies?size == 0>
            <p class="description">No movies found.</p>
        <#else>
            <div class="movie-grid">
                <#list movies as movie>
                    <div class="movie-item">
                        <img src="${movie.posterPath}" alt="${movie.name}">
                        <h2>${movie.name}</h2>
                        <p>${movie.description}</p>
                        <p><strong>Genre:</strong> ${movie.genre}</p>
                        <p><strong>Year:</strong> ${movie.year}</p>
                        <p><strong>Rating:</strong> ${movie.rating}</p>
                    </div>
                </#list>
            </div>
        </#if>
    </div>
</div>
</body>
</html>