package com.rekomendasifilm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rekomendasifilm.model.Film;
import com.rekomendasifilm.model.Rating;

public interface RatingRepository extends JpaRepository<Rating, Integer> {

    List<Rating> findByFilm(Film film);

    List<Rating> findAllByOrderByIdRatingDesc();
}