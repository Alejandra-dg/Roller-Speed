package com.rollerspeed.rollerspeed.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    private void addCommonAttributes(org.springframework.ui.Model model, String page, String title) {
        model.addAttribute("currentPage", page);
        model.addAttribute("pageTitle", title);
    }

    @GetMapping({"/", "/mision"})
    public String mision(org.springframework.ui.Model model) {
        addCommonAttributes(model, "mision", "Misión - RollerSpeed");
        return "mision";
    }

    @GetMapping("/vision")
    public String vision(org.springframework.ui.Model model) {
        addCommonAttributes(model, "vision", "Visión - RollerSpeed");
        return "vision";
    }

    @GetMapping("/valores")
    public String valores(org.springframework.ui.Model model) {
        addCommonAttributes(model, "valores", "Valores - RollerSpeed");
        return "valores";
    }

    @GetMapping("/servicios")
    public String servicios(org.springframework.ui.Model model) {
        addCommonAttributes(model, "servicios", "Servicios - RollerSpeed");
        return "servicios";
    }

    @GetMapping("/eventos")
    public String eventos(org.springframework.ui.Model model) {
        addCommonAttributes(model, "eventos", "Eventos - RollerSpeed");
        return "eventos";
    }
}
