package co.istad.kanhchana.view;

import co.istad.kanhchana.service.MovieService1;
import co.istad.kanhchana.utils.InputUtil;
import com.fasterxml.jackson.databind.JsonNode;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.ShownBorders;
import org.nocrala.tools.texttablefmt.Table;

import java.util.Scanner;

public class MovieView {

    private final Scanner scanner = new Scanner(System.in);
    private final InputUtil inputUtil = new InputUtil();

    public String showMainMenu() {
        inputUtil.printBanner();

        Table table = new Table(2, BorderStyle.UNICODE_BOX_DOUBLE_BORDER, ShownBorders.ALL);
        CellStyle center = new CellStyle(CellStyle.HorizontalAlign.CENTER);

        table.addCell("Option", center);
        table.addCell("Menu", center);

        table.addCell("1", center);
        table.addCell("Trending Movies");

        table.addCell("2", center);
        table.addCell("Movie Search");

        table.addCell("3", center);
        table.addCell("Upcoming Releases");

        table.addCell("4", center);
        table.addCell("Top Rated Movies");

        table.addCell("5", center);
        table.addCell("Exit Application");

        System.out.println(table.render());

        System.out.print("[-]Enter your option: ");
        return scanner.nextLine();
    }


    public String prompt(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }


    public void displayTable(JsonNode data, int currentPage, MovieService1 service) {

        JsonNode results = data.path("results");
        int totalPages = data.path("total_pages").asInt();
        int totalResults = data.path("total_results").asInt();

        Table table = new Table(5, BorderStyle.UNICODE_BOX_DOUBLE_BORDER, ShownBorders.ALL);
        CellStyle center = new CellStyle(CellStyle.HorizontalAlign.CENTER);

        table.addCell("ID", center);
        table.addCell("Title", center);
        table.addCell("Date", center);
        table.addCell("Rating", center);
        table.addCell("Trailer", center);

        for (JsonNode movie : results) {

            String id = movie.path("id").asText();

            table.addCell(id);
            table.addCell(movie.path("title").asText());
            table.addCell(movie.path("release_date").asText());
            table.addCell(movie.path("vote_average").asText());
            table.addCell(service.getTrailerLink(id));
        }

        System.out.println(table.render());

        System.out.printf("Page %d of %d | Total Results: %d%n",
                currentPage, totalPages, totalResults);

        Table nav = new Table(3, BorderStyle.UNICODE_BOX_DOUBLE_BORDER, ShownBorders.ALL);

        nav.addCell("[n] Next");
        nav.addCell("[p] Previous");
        nav.addCell("[g] Go To Page");

        nav.addCell("[md] Detail");
        nav.addCell("[b] Back");
        nav.addCell("[e] Exit");

        System.out.println(nav.render());
    }


    public void displayMovieDetails(JsonNode movie,
                                    JsonNode credits,
                                    JsonNode similar,
                                    MovieService1 service) {

        boolean inDetail = true;

        while (inDetail) {

            System.out.println("\n================ MOVIE INFORMATION ================\n");

            Table table = new Table(2, BorderStyle.UNICODE_BOX_DOUBLE_BORDER, ShownBorders.ALL);

            table.addCell("Title");
            table.addCell(movie.path("title").asText());

            table.addCell("Release");
            table.addCell(movie.path("release_date").asText());

            table.addCell("Rating");
            table.addCell(movie.path("vote_average").asText() + " / 10");

            table.addCell("Runtime");
            table.addCell(movie.path("runtime").asText() + " min");

            table.addCell("Budget");
            table.addCell("$" + String.format("%,d", movie.path("budget").asLong()));

            table.addCell("Genres");
            table.addCell(service.getNames(movie.path("genres")));


            JsonNode countries = movie.path("production_countries");
            String origin = "N/A";

            if (countries.isArray() && countries.size() > 0) {
                origin = countries.get(0).path("iso_3166_1").asText("N/A");
            }

            table.addCell("Origin");
            table.addCell(origin);

            System.out.println(table.render());

            System.out.println("\n--- DETAIL MENU ---");
            System.out.println("[1] Back");
            System.out.println("[2] View Cast");
            System.out.println("[3] Similar Movies");

            System.out.print("Choose option: ");
            String option = scanner.nextLine();

            switch (option) {

                case "1":
                    inDetail = false;
                    break;

                case "2":
                    System.out.println("\n=== CAST ===");
                    JsonNode cast = credits.path("cast");

                    for (int i = 0; i < Math.min(5, cast.size()); i++) {
                        System.out.println(
                                cast.get(i).path("name").asText()
                                        + " as "
                                        + cast.get(i).path("character").asText()
                        );
                    }
                    break;

                case "3":
                    System.out.println("\n=== SIMILAR MOVIES ===");
                    JsonNode simResults = similar.path("results");

                    for (int i = 0; i < Math.min(5, simResults.size()); i++) {
                        System.out.println(
                                simResults.get(i).path("title").asText()
                                        + " (" + simResults.get(i).path("release_date").asText() + ")"
                        );
                    }
                    break;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }

    public int askPageNumber(int totalPages) {

        while (true) {
            System.out.print("Enter page number (1 - " + totalPages + "): ");

            try {
                int page = Integer.parseInt(scanner.nextLine());

                if (page >= 1 && page <= totalPages) {
                    return page;
                } else {
                    System.out.println("Invalid page range!");
                }

            } catch (Exception e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }
}