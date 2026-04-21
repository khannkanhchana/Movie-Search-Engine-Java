//package utils;
//
//import model.Movie;
//import model.MovieResponse;
//import org.nocrala.tools.texttablefmt.BorderStyle;
//import org.nocrala.tools.texttablefmt.CellStyle;
//import org.nocrala.tools.texttablefmt.ShownBorders;
//import org.nocrala.tools.texttablefmt.Table;
//
//public class TableRenderer {
//
//    public static void displayTableProduct(MovieResponse response) {
//
//        Table table = new Table(
//                5,
//                BorderStyle.UNICODE_BOX_DOUBLE_BORDER,
//                ShownBorders.ALL
//        );
//
//        CellStyle center = new CellStyle(CellStyle.HorizontalAlign.CENTER);
//
//        String[] columns = {"ID", "Title", "Release", "Rating", "Trailer"};
//
//        for (String column : columns) {
//            table.addCell(column, center);
//        }
//
//        if (response.getMovies() == null) return;
//
//        for (Movie movie : response.getMovies()) {
//
//            table.addCell(String.valueOf(movie.getId()));
//            table.addCell(String.valueOf(movie.getTitle()));
//            table.addCell(String.valueOf(movie.getRelease())); // SAFE
//            table.addCell(String.valueOf(movie.getRating()));
//            table.addCell(String.valueOf(movie.getTrailer()));
//        }
//
//        System.out.println(table.render());
//    }
//}
//
////package utils;
////
////import model.Movie;
////import model.MovieResponse;
////import org.nocrala.tools.texttablefmt.BorderStyle;
////import org.nocrala.tools.texttablefmt.CellStyle;
////import org.nocrala.tools.texttablefmt.ShownBorders;
////import org.nocrala.tools.texttablefmt.Table;
////
////public class TableRenderer {
////
////    public static void displayTableProduct(MovieResponse response){
////        Table table = new Table(
////                5,
////                BorderStyle.UNICODE_BOX_DOUBLE_BORDER,
////                ShownBorders.ALL
////        );
////
////        CellStyle center = new CellStyle(
////                CellStyle.HorizontalAlign.CENTER
////        );
////
////        String[] columns = {"ID" , "Title" , "Release" , "Rating" , "Trailer"};
////
////        for (String column : columns){
////            table.addCell(column , center);
////        }
//////        table.addCell("ID");
//////        table.addCell("Title");
//////        table.addCell("Category");
//////        table.addCell("Price");
//////        table.addCell("Stock");
////        // make stream data
//////        List<Product> partialData = products.stream().skip(skip).limit(limit)
//////                .toList();
////
////        for (Movie product: response.getMovies()){
////            table.addCell(product.getId().toString());
////            table.addCell(product.getTitle());
////            table.addCell(product.getRelease().toString());
////            table.addCell(product.getRating().toString());
////            table.addCell(product.getTrailer());
////        }
////
////        System.out.println(table.render());
////    }
////
////
////
////
////}
