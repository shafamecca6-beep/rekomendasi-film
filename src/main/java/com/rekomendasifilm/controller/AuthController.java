package com.rekomendasifilm.controller;

import com.rekomendasifilm.model.User;
import com.rekomendasifilm.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String halamanLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String prosesLogin(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            RedirectAttributes redirectAttributes
    ) {
        User user = userService.login(username, password);

        if (user != null) {

            session.setAttribute("idUserLogin", user.getIdUser());
            session.setAttribute("usernameLogin", user.getUsername());
            session.setAttribute("roleLogin", user.getRole());

            if ("admin".equalsIgnoreCase(user.getRole())) {
                return "redirect:/admin-dashboard";
            }

            return "redirect:/film";
        }

        redirectAttributes.addFlashAttribute("error", "Username atau password salah!");
        return "redirect:/login";
    }

    @GetMapping("/register")
    public String halamanRegister() {
        return "register";
    }

    @PostMapping("/register")
    public String prosesRegister(
            @RequestParam String username,
            @RequestParam String password,
            RedirectAttributes redirectAttributes
    ) {
        boolean berhasil = userService.register(username, password);

        if (berhasil) {
            redirectAttributes.addFlashAttribute("success", "Register berhasil, silakan login!");
            return "redirect:/login";
        }

        redirectAttributes.addFlashAttribute("error", "Register gagal, username sudah digunakan!");
        return "redirect:/register";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}