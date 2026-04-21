package co.istad.kanhchana.service;



import co.istad.kanhchana.model.TMDBClient;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.List;

public class MovieService1 {
    private final TMDBClient client = new TMDBClient();

    public JsonNode fetchPopular(int page) throws Exception {
        return client.get("/movie/popular?language=en-US&page=" + page);
    }

    public JsonNode fetchSearch(String query, int page) throws Exception {
        return client.get("/search/movie?query=" + query.replace(" ", "%20") + "&page=" + page);
    }

    public String getTrailerLink(String movieId) {
        try {
            JsonNode videoData = client.get("/movie/" + movieId + "/videos");
            for (JsonNode v : videoData.path("results")) {
                if (v.path("type").asText().equals("Trailer")) {
                    return "https://www.youtube.com/watch?v=" + v.path("key").asText();
                }
            }
        } catch (Exception e) { return "N/A"; }
        return "N/A";
    }

    public JsonNode[] getFullDetails(String movieId) throws Exception {
        return new JsonNode[]{
                client.get("/movie/" + movieId + "?language=en-US"),
                client.get("/movie/" + movieId + "/credits"),
                client.get("/movie/" + movieId + "/similar?page=1")
        };
    }

    public String getNames(JsonNode node) {
        List<String> names = new ArrayList<>();
        for (JsonNode n : node) { names.add(n.path("name").asText()); }
        return String.join(", ", names);
    }

    public JsonNode fetchUpcoming(int page) throws Exception {
        return client.get("/movie/upcoming?language=en-US&page=" + page);
    }

    public JsonNode fetchTopRated(int page) throws Exception {
        return client.get("/movie/top_rated?language=en-US&page=" + page);
    }
}
