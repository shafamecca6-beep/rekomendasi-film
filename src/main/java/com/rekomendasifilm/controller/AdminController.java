package com.rekomendasifilm.controller;

import com.rekomendasifilm.model.Film;
import com.rekomendasifilm.model.Genre;
import com.rekomendasifilm.model.Negara;
import com.rekomendasifilm.repository.FilmRepository;
import com.rekomendasifilm.repository.GenreRepository;
import com.rekomendasifilm.repository.NegaraRepository;
import com.rekomendasifilm.repository.RatingRepository;
import com.rekomendasifilm.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AdminController {

    private final FilmRepository filmRepository;
    private final UserRepository userRepository;
    private final RatingRepository ratingRepository;
    private final GenreRepository genreRepository;
    private final NegaraRepository negaraRepository;

    public AdminController(
            FilmRepository filmRepository,
            UserRepository userRepository,
            RatingRepository ratingRepository,
            GenreRepository genreRepository,
            NegaraRepository negaraRepository
    ) {
        this.filmRepository = filmRepository;
        this.userRepository = userRepository;
        this.ratingRepository = ratingRepository;
        this.genreRepository = genreRepository;
        this.negaraRepository = negaraRepository;
    }

    private boolean bukanAdmin(HttpSession session) {
        String role = (String) session.getAttribute("roleLogin");
        return role == null || !"admin".equalsIgnoreCase(role);
    }

    @GetMapping({"/admin/dashboard", "/admin-dashboard"})
    public String dashboardAdmin(HttpSession session, Model model) {

        if (bukanAdmin(session)) {
            return "redirect:/login";
        }

        model.addAttribute("totalFilm", filmRepository.count());
        model.addAttribute("totalUser", userRepository.count());
        model.addAttribute("totalRating", ratingRepository.count());
        model.addAttribute("totalTrending", filmRepository.countByTrendingTrue());

        model.addAttribute("username", session.getAttribute("usernameLogin"));

        model.addAttribute("films", filmRepository.findAll());
        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("ratings", ratingRepository.findAll());

        return "admin-dashboard";
    }

    @GetMapping("/admin/film/tambah")
    public String formTambahFilm(HttpSession session, Model model) {

        if (bukanAdmin(session)) {
            return "redirect:/login";
        }

        model.addAttribute("judulForm", "Tambah Film");
        model.addAttribute("film", new Film());
        model.addAttribute("genres", genreRepository.findAll());
        model.addAttribute("negaras", negaraRepository.findAll());
        model.addAttribute("mode", "tambah");

        return "admin-film-form";
    }

    @PostMapping("/admin/film/simpan")
    public String simpanFilm(
            @RequestParam String judul,
            @RequestParam Integer idGenre,
            @RequestParam Double rating,
            @RequestParam String sinopsis,
            @RequestParam Integer tahun,
            @RequestParam Integer idNegara,
            @RequestParam String gambar,
            @RequestParam(required = false) Boolean trending,
            HttpSession session
    ) {
        if (bukanAdmin(session)) {
            return "redirect:/login";
        }

        Genre genre = genreRepository.findById(idGenre).orElse(null);
        Negara negara = negaraRepository.findById(idNegara).orElse(null);

        if (genre == null || negara == null) {
            return "redirect:/admin/film/tambah";
        }

        Film film = new Film();
        film.setJudul(judul);
        film.setGenre(genre);
        film.setRating(rating);
        film.setSinopsis(sinopsis);
        film.setTahun(tahun);
        film.setNegara(negara);
        film.setGambar(gambar);
        film.setTrending(trending != null);

        filmRepository.save(film);

        return "redirect:/admin-dashboard#film";
    }

    @GetMapping("/admin/film/edit/{id}")
    public String formEditFilm(
            @PathVariable Integer id,
            HttpSession session,
            Model model
    ) {
        if (bukanAdmin(session)) {
            return "redirect:/login";
        }

        Film film = filmRepository.findById(id).orElse(null);

        if (film == null) {
            return "redirect:/admin-dashboard#film";
        }

        model.addAttribute("judulForm", "Edit Film");
        model.addAttribute("film", film);
        model.addAttribute("genres", genreRepository.findAll());
        model.addAttribute("negaras", negaraRepository.findAll());
        model.addAttribute("mode", "edit");

        return "admin-film-form";
    }

    @PostMapping("/admin/film/update")
    public String updateFilm(
            @RequestParam Integer idFilm,
            @RequestParam String judul,
            @RequestParam Integer idGenre,
            @RequestParam Double rating,
            @RequestParam String sinopsis,
            @RequestParam Integer tahun,
            @RequestParam Integer idNegara,
            @RequestParam String gambar,
            @RequestParam(required = false) Boolean trending,
            HttpSession session
    ) {
        if (bukanAdmin(session)) {
            return "redirect:/login";
        }

        Film film = filmRepository.findById(idFilm).orElse(null);
        Genre genre = genreRepository.findById(idGenre).orElse(null);
        Negara negara = negaraRepository.findById(idNegara).orElse(null);

        if (film == null || genre == null || negara == null) {
            return "redirect:/admin-dashboard#film";
        }

        film.setJudul(judul);
        film.setGenre(genre);
        film.setRating(rating);
        film.setSinopsis(sinopsis);
        film.setTahun(tahun);
        film.setNegara(negara);
        film.setGambar(gambar);
        film.setTrending(trending != null);

        filmRepository.save(film);

        return "redirect:/admin-dashboard#film";
    }

    @GetMapping("/admin/film/hapus/{id}")
    public String hapusFilm(@PathVariable Integer id, HttpSession session) {

        if (bukanAdmin(session)) {
            return "redirect:/login";
        }

        filmRepository.deleteById(id);

        return "redirect:/admin-dashboard#film";
    }

    @GetMapping("/admin/user/hapus/{id}")
    public String hapusUser(@PathVariable Integer id, HttpSession session) {

        if (bukanAdmin(session)) {
            return "redirect:/login";
        }

        userRepository.deleteById(id);

        return "redirect:/admin-dashboard#user";
    }

    @GetMapping("/admin/rating/hapus/{id}")
    public String hapusRating(@PathVariable Integer id, HttpSession session) {

        if (bukanAdmin(session)) {
            return "redirect:/login";
        }

        ratingRepository.deleteById(id);

        return "redirect:/admin-dashboard#ulasan";
    }
}