package br.com.carstore.controller;

import br.com.carstore.model.CarDTO;
import br.com.carstore.service.CarService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class HomeController {

    private final CarService carService;

    public HomeController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping("/index")
    public String index(Model model) {
        List<CarDTO> cars = carService.findAll();
        model.addAttribute("cars", cars);
        return "index";
    }

    @PostMapping("/cars/delete/{id}")
    public String deleteCar(@PathVariable String id) {
        carService.deleteById(id);
        return "redirect:/admin/cars";
    }

    @GetMapping("/cars/edit/{id}")
    public String editCar(@PathVariable String id, Model model) {
        CarDTO carDTO = carService.findById(id);
        if (carDTO == null) {
            return "redirect:/admin/cars";
        }
        model.addAttribute("car", carDTO);
        model.addAttribute("action", "edit");
        model.addAttribute("pageTitle", "Editar Carro - " + carDTO.getName());
        return "car-form";
    }

    @PostMapping("/cars/update/{id}")
    public String updateCar(@PathVariable String id, @ModelAttribute CarDTO car) {
        carService.update(id, car);
        return "redirect:/admin/cars";
    }
}