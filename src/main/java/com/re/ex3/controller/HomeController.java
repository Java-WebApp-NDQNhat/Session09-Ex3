package com.re.ex3.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping({"", "/"})
public class HomeController {
    @PostMapping("/change-theme")
    public ResponseEntity<?> changeTheme(@RequestParam("theme") String theme, HttpServletResponse res) {
        if (theme == null || (!theme.equals("light") && !theme.equals("dark"))) {
            return ResponseEntity.badRequest().body("Invalid theme!!");
        }

        Cookie themeCookie = new Cookie("theme", theme);
        themeCookie.setAttribute("SameSite", "strict");
        themeCookie.setHttpOnly(true);
        themeCookie.setMaxAge(30*60*60*24);
        themeCookie.setSecure(true);

        return ResponseEntity.ok().body("Current theme: "+ theme);
    }

    @GetMapping("/")
    public String getHome(@CookieValue(value = "theme", required = false) String theme, Model model) {
        String current = theme;

        if (theme == null || (!theme.equals("light") && !theme.equals("dark"))) {
            current = "light";
        }
        model.addAttribute("theme", current);
        return "home";
    }
}
