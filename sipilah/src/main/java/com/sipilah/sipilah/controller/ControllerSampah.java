package com.sipilah.sipilah.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.sipilah.sipilah.model.Transaksi;
import com.sipilah.sipilah.service.LayananSampah;

@Controller
public class ControllerSampah {

    private final LayananSampah service;

    public ControllerSampah(LayananSampah s) {
        this.service = s;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("transaksi", service.getTransaksi());
        model.addAttribute("total", service.totalSampah());
        model.addAttribute("data", new Transaksi());
        return "index";
    }

    @PostMapping("/save")
    public String save(Transaksi t) {
        service.simpanTransaksi(t);
        return "redirect:/";
    }
}