package co.istad.kanhchana.model;



import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class TMDBClient {
    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    public JsonNode get(String path) throws Exception {
        String baseUrl = "https://api.themoviedb.org/3";
        String token = "eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiJkNTliNzhiZmZiMjJlYzFjNzAyOWI1ZjNiNzYyZTQwZiIsIm5iZiI6MTc3NjY1MjY4NC41NDEsInN1YiI6IjY5ZTU5MThjMTUzOTE1ZTA1NTg0ZjUxNSIsInNjb3BlcyI6WyJhcGlfcmVhZCJdLCJ2ZXJzaW9uIjoxfQ.FzEkb2ddbfiRhPcu5BIu13pYM-xigXAjRQYw4cFYCXQ";
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + path))
                .header("Authorization", "Bearer " + token)
                .header("accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        return mapper.readTree(response.body());
    }
}