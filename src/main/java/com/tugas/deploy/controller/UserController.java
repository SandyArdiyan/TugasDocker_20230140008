package com.tugas.deploy.controller;

import com.tugas.deploy.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class UserController {

    // List untuk menyimpan data mahasiswa secara sementara di RAM
    private static final List<User> listMahasiswa = new ArrayList<>();

    @GetMapping({"/", "/login"})
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam String username, @RequestParam String password) {
        // Sesuai instruksi gambar: user admin, pass bebas (nim)
        if ("admin".equalsIgnoreCase(username)) {
            return "redirect:/home";
        }
        return "redirect:/login";
    }

    @GetMapping("/home")
    public String homePage(Model model) {
        model.addAttribute("daftarMahasiswa", listMahasiswa);
        return "home";
    }

    @GetMapping("/form")
    public String formPage(Model model) {
        // Kirim objek user kosong ke form agar tidak Error 500
        model.addAttribute("userObjek", new User());
        return "form";
    }

    @PostMapping("/submit-form")
    public String submitForm(@ModelAttribute("userObjek") User mhs) {
        listMahasiswa.add(mhs);
        return "redirect:/home";
    }

    @GetMapping("/logout")
    public String logout() {
        return "redirect:/login";
    }
}