package co.istad.kanhchana;

import co.istad.kanhchana.controller.MovieController;
import co.istad.kanhchana.service.MovieService1;
import co.istad.kanhchana.view.MovieView;


public class App {
    public static void main(String[] args) {
        MovieService1 service = new MovieService1();
        MovieView view = new MovieView();
        MovieController controller = new MovieController(service, view);

        controller.start();
    }
}


//
//
//import model.MovieResponse;
//import service.MovieService;
//import service.MovieServiceImpl;
//import utils.TableRenderer;
//
//import java.util.Scanner;
//
//public class App {
//
//    private static final MovieService service = new MovieServiceImpl();
//    private static final Scanner scanner = new Scanner(System.in);
//
//    private static int pageSize = 5;
//    private static int pageNumber = 1;
//    private static int skip = 0;
//
//    private static void updateSkip() {
//        skip = (pageNumber - 1) * pageSize;
//    }
//
//    public static void main(String[] args) {
//
//        while (true) {
//
//            updateSkip();
//
//            MovieResponse response =
//                    service.getDummyMovies(skip, pageSize);
//
//            TableRenderer.displayTableProduct(response);
//
//            System.out.printf("Page %d\n", pageNumber);
//
//            System.out.println("""
//                [n] Next Page
//                [p] Previous Page
//                [gt] Go To Page
//                [e] Exit
//                """);
//
//            System.out.print("Choose: ");
//            String op = scanner.next();
//
//            switch (op.toLowerCase()) {
//                case "n" -> pageNumber++;
//                case "p" -> pageNumber = Math.max(1, pageNumber - 1);
//                case "gt" -> {
//                    System.out.print("Page: ");
//                    pageNumber = scanner.nextInt();
//                }
//                case "e" -> System.exit(0);
//            }
//        }
//    }
//}



//import model.MovieResponse;
//import service.MovieService;
//import service.MovieServiceImpl;
//import utils.TableRenderer;
//
//import java.util.Scanner;
//
//public class App {
//
//    private static final MovieService service = new MovieServiceImpl();
//    private static final Scanner scanner =new Scanner(System.in);
//
//    private static int pageSize = 5;
//    private static int pageNumber = 1;
//    private static int skip = (pageNumber-1 )* pageSize;
//    private static int totalPages =
//            (service.getAll().size() + pageSize - 1) / pageSize;
//
//    private static void updatePageNumber(int pageNum){
//        if (pageNum<1) {
//            pageNumber = 1;
//            return;
//        }
//
//        if (pageNum> totalPages){
//            pageNumber = totalPages;
//            return;
//        }
//        pageNumber = pageNum;
//        skip = (pageNumber - 1 ) * pageSize;
//
//    }
//
//    public static void main(String[] args) {
////        List<Product> products = service.getAll();
//
//
//            while (true){
//                MovieResponse response = service.getDummyMovies(skip, pageSize);
//                TableRenderer.displayTableProduct(response);
//                System.out.printf("Page %d / %d\n", pageNumber, totalPages);
//                System.out.println("""
//                    [n]  Next Page
//                    [p]  Previous Page
//                    [gt] Go To Page
//                    [e]  Exit
//                    """);
//                System.out.print("Choose an option: ");
//                String op = scanner.next();
//
//
//                switch (op.toLowerCase()){
//                    case "n" -> {
//                        updatePageNumber(pageNumber + 1);
//                    }
//                    case "p" -> {
//                        updatePageNumber(pageNumber - 1);
//                    }
//                    case "gt" -> {
//                        System.out.print("[!] Enter page number: ");
//                        int page = scanner.nextInt();
//                        updatePageNumber(page);
//                    }
//                    case "e" -> System.exit(0);
//            }
//
//            }
//        }
//
//    }
//
