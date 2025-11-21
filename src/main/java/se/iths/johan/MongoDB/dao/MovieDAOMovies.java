package se.iths.johan.MongoDB.dao;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Projections;
import com.mongodb.client.model.Sorts;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.InsertOneResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.Document;
import org.bson.conversions.Bson;
import se.iths.johan.MongoDB.model.Genre;
import se.iths.johan.MongoDB.model.Movie;

import java.util.ArrayList;
import java.util.List;

public class MovieDAOMovies implements MovieDAO<Movie> {

    private final MongoCollection<Document> collection;

    public MovieDAOMovies(MongoCollection<Document> collection) {
        this.collection = collection;
    }


    @Override
    public void insert(String title, int year) {
        InsertOneResult result = collection.insertOne(new Document("title", title).append("year", year));
        if (result.wasAcknowledged()) {
            System.out.println("Movie " + title + " has been added to the collection");
        } else {
            System.out.println("Movie " + title + " has NOT been added to the collection");
        }

    }

    @Override
    public List<Movie> findAll() {
        List<Document> movies = collection.find().into(new ArrayList<>());
        return movies.stream()
                .map(document -> Movie.fromDocument(document))
                .toList();
    }

    @Override
    public Movie findByTitle(String title) {

        Document document = collection.find(Filters.eq("title", title)).first();
        return Movie.fromDocument(document);
    }

    @Override
    public void deleteByTitle(String title) {

        DeleteResult result = collection.deleteOne(Filters.eq("title", title));
        if (result.getDeletedCount() > 0) {
            System.out.println("Deleted title: " + title);
            System.out.println("Number of deleted titles: " + result.getDeletedCount());
        } else {
            System.out.println("found no title matching: " + title);
        }


    }

    @Override
    public void updateByTitle(String title, String year) {

        UpdateResult result = collection.updateOne(
                Filters.eq("title", title),
                Updates.set("year", year));
        if (result.getModifiedCount() > 0) {
            System.out.println("Updated title: " + title + " with new year: " + year);
            System.out.println("Number of updated titles: " + result.getModifiedCount());
        } else {
            System.out.println("found no title matching: " + title);
        }

    }

    @Override
    public void addGenreToTitle(String title, Genre genre) {

        Document genres = genre.toDocument();

        UpdateResult result = collection.updateOne(
                Filters.eq("title", title),
                Updates.addToSet("genres", genres));

        if (result.getModifiedCount() > 0) {
            System.out.println("Updated title: " + title + " with new genre: " + genre);
        } else {
            System.out.println("found no title matching: " + title);
        }

    }

    @Override
    public List<Movie> findByGenre(String genre) {
        List<Movie> movies = new ArrayList<>();

        FindIterable<Document> documents = collection.find(Filters.eq("genres.name", genre));
        for (Document document : documents) {
            movies.add(Movie.fromDocument(document));

        }
        return movies;

    }

    @Override
    public void filterByYear(int min, int max) {

//        Bson projection = Projections.fields(Projections.include("year", "title"));

        Bson projection = Projections.fields(Projections.excludeId(), Projections.include("year", "title"));
        Bson sorting = Sorts.ascending("year");

        Bson filter = Filters.and(
                Filters.gte("year", min),
                Filters.lt("year", max)
        );

        FindIterable<Document> result = collection.find(filter)
                .projection(projection)
                .sort(sorting);

        for (Document document : result) {
            System.out.println(document.toJson());
        }


    }


}
