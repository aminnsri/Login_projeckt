package org.example.login.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LibrarianController {

    @GetMapping("/librarian")
    @PreAuthorize("hasRole('LIBRARIAN')")
    public String librarianPage() {

        return "librarian";
    }
}