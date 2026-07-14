package com.rekomendasifilm.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.rekomendasifilm.model.Film;
import com.rekomendasifilm.service.FilmService;
import com.rekomendasifilm.service.RatingService;
import com.rekomendasifilm.repository.GenreRepository;
import com.rekomendasifilm.repository.NegaraRepository;
import java.util.List;

@Controller
@RequestMapping("/film")
public class FilmController {

    private final FilmService filmService;
    private final RatingService ratingService;
    private final GenreRepository genreRepository;
    private final NegaraRepository negaraRepository;

    public FilmController(
            FilmService filmService,
            RatingService ratingService,
            GenreRepository genreRepository,
            NegaraRepository negaraRepository
    ) {
        this.filmService = filmService;
        this.ratingService = ratingService;
        this.genreRepository = genreRepository;
        this.negaraRepository = negaraRepository;
    }

    @GetMapping
    public String semuaFilm(HttpSession session, Model model) {
        if (session.getAttribute("idUserLogin") == null) {
            return "redirect:/login";
        }

        model.addAttribute("films", filmService.tampilkanSemuaFilm());
        model.addAttribute("genres", genreRepository.findAll());
        model.addAttribute("negaras", negaraRepository.findAll());
        model.addAttribute("judulHalaman", "Daftar Semua Film");
        return "film";
    }

    @GetMapping("/trending")
    public String filmTrending(HttpSession session, Model model) {
        if (session.getAttribute("idUserLogin") == null) {
            return "redirect:/login";
        }

        model.addAttribute("films", filmService.tampilkanTrending());
        model.addAttribute("genres", genreRepository.findAll());
        model.addAttribute("negaras", negaraRepository.findAll());
        model.addAttribute("judulHalaman", "Film Trending");

        return "film";
    }

    @GetMapping("/filter")
    public String filterFilm(
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) String negara,
            HttpSession session,
            Model model
    ) {

        if (session.getAttribute("idUserLogin") == null) {
            return "redirect:/login";
        }

        List<Film> films = filmService.cariFilm(genre, negara);

        model.addAttribute("films", films);
        model.addAttribute("genres", genreRepository.findAll());
        model.addAttribute("negaras", negaraRepository.findAll());
        model.addAttribute("judulHalaman", "Hasil Pencarian");

        return "film";
    }

    @PostMapping("/rating")
    public String beriRating(
            @RequestParam Integer idFilm,
            @RequestParam Integer nilaiRating,
            @RequestParam String komentar,
            HttpSession session,
            RedirectAttributes redirectAttributes
    ) {

        Integer idUser =
                (Integer) session.getAttribute("idUserLogin");

        if (idUser == null) {
            return "redirect:/login";
        }

        boolean berhasil =
                ratingService.tambahRating(
                        idUser,
                        idFilm,
                        nilaiRating,
                        komentar);

        if (berhasil) {
            redirectAttributes.addFlashAttribute(
                    "success",
                    "Rating dan komentar berhasil disimpan!");
        } else {
            redirectAttributes.addFlashAttribute(
                    "error",
                    "Gagal menyimpan rating!");
        }

        return "redirect:/film";
    }

    @GetMapping("/rekomendasi")
    public String rekomendasi(HttpSession session, Model model) {
        Integer idUser = (Integer) session.getAttribute("idUserLogin");

        if (idUser == null) {
            return "redirect:/login";
        }

        List<Film> rekomendasi = filmService.rekomendasiFilm(idUser);

        model.addAttribute("films", rekomendasi);
        model.addAttribute("judulHalaman", "Rekomendasi Untuk Saya");
        model.addAttribute("genres", genreRepository.findAll());
        model.addAttribute("negaras", negaraRepository.findAll());

        return "rekomendasi";
    }

    @GetMapping("/review")
    public String review(
            HttpSession session,
            Model model) {

        if (session.getAttribute("idUserLogin") == null) {
            return "redirect:/login";
        }

        model.addAttribute(
                "films",
                filmService.tampilkanSemuaFilm());

        model.addAttribute(
                "judulHalaman",
                "Review Film");

        return "review";
    }
}