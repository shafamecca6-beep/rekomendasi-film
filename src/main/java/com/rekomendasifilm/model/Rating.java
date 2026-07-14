package com.rekomendasifilm.model;

import jakarta.persistence.*;

@Entity
@Table(name = "rating")
public class Rating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rating")
    private Integer idRating;

    @ManyToOne
    @JoinColumn(name = "id_user")
    private User user;

    @ManyToOne
    @JoinColumn(name = "id_film")
    private Film film;

    @Column(name = "nilai_rating")
    private Integer nilaiRating;

    @Column(name = "komentar")
    private String komentar;

    public Rating() {
    }

    public Rating(User user, Film film,
                  Integer nilaiRating,
                  String komentar) {

        this.user = user;
        this.film = film;
        this.nilaiRating = nilaiRating;
        this.komentar = komentar;
    }

    public Integer getIdRating() {
        return idRating;
    }

    public void setIdRating(Integer idRating) {
        this.idRating = idRating;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        this.film = film;
    }

    public Integer getNilaiRating() {
        return nilaiRating;
    }

    public void setNilaiRating(Integer nilaiRating) {
        this.nilaiRating = nilaiRating;
    }

    public String getKomentar() {
        return komentar;
    }

    public void setKomentar(String komentar) {
        this.komentar = komentar;
    }
}