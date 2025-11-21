package se.iths.johan.MongoDB.dao;

import se.iths.johan.MongoDB.model.Genre;

import java.util.List;

public interface MovieDAO<T> {

    void insert(String title, int year);

    List<T> findAll();

    T findByTitle(String title);

    void deleteByTitle(String title);

    void updateByTitle(String title, String newTitle);

    void addGenreToTitle(String title, Genre genre);

    List<T> findByGenre(String genre);

    void filterByYear(int min, int max);

}
