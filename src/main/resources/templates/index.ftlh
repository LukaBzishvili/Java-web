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
                <img src="https://m.media-amazon.com/images/I/81p+xe8cbnL.jpg" alt="${movieName} Poster">
            </div>

            <h2>${movieName}</h2>
            <p class="description">${description}</p>

            <div class="details">
                <p><span>Rating:</span> ${rating}</p>
                <p><span>Genre:</span> ${genre}</p>
                <p><span>Year:</span> ${year}</p>
            </div>

            <button class="watch-btn">Watch Now</button>
        </div>
    </div>
</body>
</html>