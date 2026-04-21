package co.istad.kanhchana.controller;

import co.istad.kanhchana.service.MovieService1;
import co.istad.kanhchana.view.MovieView;
import com.fasterxml.jackson.databind.JsonNode;

public class MovieController {

    private final MovieService1 service;
    private final MovieView view;

    public MovieController(MovieService1 service, MovieView view) {
        this.service = service;
        this.view = view;
    }

    public void start() {

        while (true) {

            String mainChoice = view.showMainMenu();

            if (mainChoice.equals("5")) {
                System.out.println("Exit program...");
                break;
            }

            if (mainChoice.matches("[1-4]")) {
                runPaginationLoop(mainChoice);
            } else {
                System.out.println("Invalid option!");
            }
        }
    }

    private void runPaginationLoop(String mode) {

        int currentPage = 1;
        String query = "";

        if (mode.equals("2")) {
            query = view.prompt("Search title movie: ");
        }

        while (true) {

            try {
                JsonNode data;

                switch (mode) {
                    case "1" -> data = service.fetchPopular(currentPage);
                    case "2" -> data = service.fetchSearch(query, currentPage);
                    case "3" -> data = service.fetchUpcoming(currentPage);
                    case "4" -> data = service.fetchTopRated(currentPage);
                    default -> throw new IllegalStateException("Invalid mode");
                }

                int totalPages = data.path("total_pages").asInt();

                view.displayTable(data, currentPage, service);

                String cmd = view.prompt("\n[-]Choose option: ").toLowerCase();

                switch (cmd) {


                    case "n" -> {
                        if (currentPage < totalPages) {
                            currentPage++;
                        } else {
                            System.out.println("Already last page!");
                        }
                    }

                    case "p" -> {
                        if (currentPage > 1) {
                            currentPage--;
                        } else {
                            System.out.println("Already first page!");
                        }
                    }


                    case "g" -> {
                        currentPage = view.askPageNumber(totalPages);
                    }


                    case "md" -> {
                        String id = view.prompt("Enter Movie ID: ");
                        JsonNode[] details = service.getFullDetails(id);
                        view.displayMovieDetails(details[0], details[1], details[2], service);
                    }


                    case "b" -> {
                        return;
                    }


                    case "e" -> {
                        System.out.println("Exiting...");
                        System.exit(0);
                    }

                    default -> System.out.println("Invalid command!");
                }

            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
                break;
            }
        }
    }
}