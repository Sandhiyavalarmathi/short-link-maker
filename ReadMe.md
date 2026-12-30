## Solution flow
1. The user selects whether to create or retrieve a short URL.
2. A long URL is converted into a short code.
3. The short code is used to retrieve the original URL.
4. The application counts generated URLs and successful URL retrievals.
5. Invalid input, unknown short codes, and unexpected input errors are handled in `main`.

## File working
- `Main.java` contains the application entry point, menu, input handling, exception handling, and the `UrlShortener` implementation.
- `Shortner.java` defines the operations for shortening a URL and retrieving the original URL.
- `Url.java` stores one original URL.
- `ShortUrl.java` stores one generated short code.
- `UrlStorage.java` stores mappings between short codes and URLs and tracks access count for each code.
- `Tracker.java` maintains and increments a counter.

