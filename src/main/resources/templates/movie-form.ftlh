<#import "/spring.ftl" as spring>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add Movie</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
<div class="container">
    <div class="movie-card wide-card">
        <h1>Add Movie</h1>

        <form action="/movies" method="post" enctype="multipart/form-data" class="movie-form">

            <div class="form-group">
                <label for="name">Name</label>
                <@spring.bind "movieForm.name"/>
                <input id="name" type="text" name="name" value="${spring.status.value!}">
                <#if spring.status.error>
                    <div class="error-message">${spring.status.errorMessages[0]}</div>
                </#if>
            </div>

            <div class="form-group">
                <label for="description">Description</label>
                <@spring.bind "movieForm.description"/>
                <textarea id="description" name="description">${spring.status.value!}</textarea>
                <#if spring.status.error>
                    <div class="error-message">${spring.status.errorMessages[0]}</div>
                </#if>
            </div>

            <div class="form-group">
                <label for="rating">Rating</label>
                <@spring.bind "movieForm.rating"/>
                <input id="rating" type="number" step="0.1" name="rating" value="${spring.status.value!}">
                <#if spring.status.error>
                    <div class="error-message">${spring.status.errorMessages[0]}</div>
                </#if>
            </div>

            <div class="form-group">
                <label for="genre">Genre</label>
                <@spring.bind "movieForm.genre"/>
                <input id="genre" type="text" name="genre" value="${spring.status.value!}">
                <#if spring.status.error>
                    <div class="error-message">${spring.status.errorMessages[0]}</div>
                </#if>
            </div>

            <div class="form-group">
                <label for="year">Year</label>
                <@spring.bind "movieForm.year"/>
                <input id="year" type="number" name="year" value="${spring.status.value!}">
                <#if spring.status.error>
                    <div class="error-message">${spring.status.errorMessages[0]}</div>
                </#if>
            </div>

            <div class="form-group">
                <label for="poster">Poster</label>
                <input id="poster" type="file" name="poster">
            </div>

            <div class="actions">
                <button class="watch-btn" type="submit">Save Movie</button>
                <a class="watch-btn secondary-btn" href="/movies">Back</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>