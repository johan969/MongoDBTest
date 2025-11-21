package se.iths.johan.MongoDB.model;

import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;

public class Movie {

    private String title;
    private int year;
    private List<Genre> genres;
    private ObjectId id;


    public Movie(String title, int year, List<Genre> genres) {
        this.title = title;
        this.year = year;
        this.genres = genres;
    }

    public Movie(String title, int year, List<Genre> genres, ObjectId id) {
        this.title = title;
        this.year = year;
        this.genres = genres;
        this.id = id;
    }

    public Movie() {
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public List<Genre> getGenres() {
        return genres;
    }

    public void setGenres(List<Genre> genres) {
        this.genres = genres;
    }

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public Document toDocument() {
        List<Document> genreList = new ArrayList<>();
        if (this.genres != null) {
            genreList = this.genres.stream()
                    .map(Genre::toDocument)
                    .toList();
        }
        Document document = new Document()
                .append("title", this.title)
                .append("year", this.year);
        if (this.id != null) {
            document.append("_id", this.id);
        }
        return document;
    }

    public static Movie fromDocument(Document document) {
        Movie movie = new Movie();
        movie.setId(document.getObjectId("_id"));
        movie.setTitle(document.getString("title"));
        movie.setYear(document.getInteger("year"));

        List<Document> genres = document.getList("genres", Document.class);

        List<Genre> genreList = new ArrayList<>();
        if (genres != null) {
            genreList = genres.stream()
                    .map(Genre::fromDocument)
                    .toList();
        }

        movie.setGenres(genreList);
        return movie;

    }

    @Override
    public String toString() {
        return "Movie{" +
                "title='" + title + '\'' +
                ", year=" + year +
                ", genres=" + genres +
                ", id=" + id +
                '}' + "\n";
    }
}
