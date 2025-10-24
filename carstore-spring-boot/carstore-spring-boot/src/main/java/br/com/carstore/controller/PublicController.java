package br.com.carstore.controller;

import br.com.carstore.model.CarDTO;
import br.com.carstore.service.CarService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class PublicController {

    private final CarService carService;

    public PublicController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping({"/", "/catalog"})
    public String catalog(Model model) {
        List<CarDTO> cars = carService.findAll();
        model.addAttribute("cars", cars);
        model.addAttribute("pageTitle", "Catálogo de Carros - CarStore");
        return "index";
    }

    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("pageTitle", "Login - CarStore");
        return "login";
    }
}