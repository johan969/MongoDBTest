package se.iths.johan.MongoDB;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import se.iths.johan.MongoDB.dao.MovieDAO;
import se.iths.johan.MongoDB.dao.MovieDAOMovies;


public class Main {

    public static void main(String[] args) {

        String uri = "mongodb+srv://johan:abcd1234@cluster0.oxyhjul.mongodb.net/my_database?retryWrites=true&w=majority";


        try (MongoClient client = MongoClients.create(uri)) {
            MongoDatabase db = client.getDatabase("moviesdb");
            MongoCollection<Document> collection = db.getCollection("movies");

            MovieDAO movieDAO = new MovieDAOMovies(collection);


//            movieDAO.addGenreToTitle("Pulp Fiction", new Genre("Crime", "Criminals"));

//            System.out.println(movieDAO.findByGenre("Crime"));

//            movieDAO.filterByYear(1990, 2010);

            System.out.println(movieDAO.findAll());


        }


    }
}
