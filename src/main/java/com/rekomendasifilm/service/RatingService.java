package com.rekomendasifilm.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rekomendasifilm.model.Film;
import com.rekomendasifilm.model.Rating;
import com.rekomendasifilm.model.User;
import com.rekomendasifilm.repository.RatingRepository;
import com.rekomendasifilm.repository.UserRepository;

@Service
public class RatingService {

    private final RatingRepository ratingRepository;
    private final UserRepository userRepository;
    private final FilmService filmService;

    public RatingService(
            RatingRepository ratingRepository,
            UserRepository userRepository,
            FilmService filmService) {

        this.ratingRepository = ratingRepository;
        this.userRepository = userRepository;
        this.filmService = filmService;
    }

    public boolean tambahRating(
            Integer idUser,
            Integer idFilm,
            Integer nilaiRating,
            String komentar) {

        User user = userRepository.findById(idUser).orElse(null);
        Film film = filmService.getFilmById(idFilm);

        if (user == null || film == null) {
            return false;
        }

        Rating rating = new Rating(
                user,
                film,
                nilaiRating,
                komentar);

        ratingRepository.save(rating);

        return true;
    }

    public List<Rating> getRatingByFilm(Integer idFilm) {
    

        Film film = filmService.getFilmById(idFilm);

        if (film == null) {
            return List.of();
        }

        return ratingRepository.findByFilm(film);
    }
    
    public List<Rating> getSemuaRating() {
        return ratingRepository.findAll();
    }
}

 