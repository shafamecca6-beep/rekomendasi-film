package com.rekomendasifilm.repository;

import com.rekomendasifilm.model.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FilmRepository extends JpaRepository<Film, Integer> {

    List<Film> findByTrendingTrueOrderByIdFilmAsc();

    long countByTrendingTrue();

    @Query("""
        SELECT f
        FROM Film f
        WHERE LOWER(f.genre.namaGenre) = LOWER(:genre)
        ORDER BY f.idFilm ASC
    """)
    List<Film> cariBerdasarkanGenre(@Param("genre") String genre);

    @Query("""
        SELECT f
        FROM Film f
        WHERE LOWER(f.negara.namaNegara) = LOWER(:negara)
        ORDER BY f.idFilm ASC
    """)
    List<Film> cariBerdasarkanNegara(@Param("negara") String negara);

    @Query("""
        SELECT f
        FROM Film f
        WHERE LOWER(f.genre.namaGenre) = LOWER(:genre)
          AND LOWER(f.negara.namaNegara) = LOWER(:negara)
        ORDER BY f.idFilm ASC
    """)
    List<Film> cariBerdasarkanGenreDanNegara(
            @Param("genre") String genre,
            @Param("negara") String negara);

    @Query("""
        SELECT f
        FROM Film f
        WHERE LOWER(f.judul) = LOWER(:judul)
    """)
    Film cariByJudul(@Param("judul") String judul);

    @Query(value = """
        SELECT DISTINCT f.*
        FROM film f
        JOIN genre g ON f.id_genre = g.id_genre
        JOIN negara n ON f.id_negara = n.id_negara
        WHERE f.id_genre IN (
            SELECT DISTINCT f2.id_genre
            FROM rating r1
            JOIN film f2 ON r1.id_film = f2.id_film
            WHERE r1.id_user IN (
                SELECT DISTINCT r2.id_user
                FROM rating r
                JOIN rating r2 ON r.id_film = r2.id_film
                WHERE r.id_user = :idUser
                AND r2.id_user <> :idUser
            )
        )
        AND f.id_film NOT IN (
            SELECT id_film
            FROM rating
            WHERE id_user = :idUser
        )
        ORDER BY f.rating DESC
        """, nativeQuery = true)
    List<Film> rekomendasiFilm(@Param("idUser") Integer idUser);

}