package com.rekomendasifilm.service;

import org.springframework.stereotype.Service;

import com.rekomendasifilm.model.Film;
import com.rekomendasifilm.repository.FilmRepository;

import java.util.List;

@Service
public class FilmService {

    private final FilmRepository filmRepository;

    public FilmService(FilmRepository filmRepository) {
        this.filmRepository = filmRepository;
    }

    public List<Film> tampilkanSemuaFilm() {
        return filmRepository.findAll();
    }

    public List<Film> tampilkanTrending() {
        return filmRepository.findByTrendingTrueOrderByIdFilmAsc();
    }

    // Method baru untuk filter
    public List<Film> cariFilm(String genre, String negara) {

        if ((genre == null || genre.isBlank()) &&
            (negara == null || negara.isBlank())) {
            return filmRepository.findAll();
        }

        if (genre != null && !genre.isBlank() &&
            (negara == null || negara.isBlank())) {
            return filmRepository.cariBerdasarkanGenre(genre);
        }

        if ((genre == null || genre.isBlank()) &&
            negara != null && !negara.isBlank()) {
            return filmRepository.cariBerdasarkanNegara(negara);
        }

        return filmRepository.cariBerdasarkanGenreDanNegara(genre, negara);
    }

    public List<Film> rekomendasiFilm(Integer idUser) {
        return filmRepository.rekomendasiFilm(idUser);
    }

    public Film getFilmByJudul(String judul) {
        return filmRepository.cariByJudul(judul);
    }

    public Film getFilmById(Integer idFilm) {
        return filmRepository.findById(idFilm).orElse(null);
    }
}