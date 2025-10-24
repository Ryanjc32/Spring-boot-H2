package br.com.carstore.controller;

import br.com.carstore.model.CarDTO;
import br.com.carstore.service.CarService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.util.List;


@Controller
@RequestMapping("/admin")
public class AdminController {

    private final CarService carService;

    public AdminController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping("/")
    public String adminHome() {
        return "redirect:/admin/cars";
    }

    @GetMapping("/cars")
    public String listCars(Model model) {
        List<CarDTO> cars = carService.findAll();
        model.addAttribute("cars", cars);
        model.addAttribute("pageTitle", "Gerenciar Carros - CarStore");
        return "cars-list";
    }

    @GetMapping("/cars/new")
    public String newCarForm(Model model) {
        model.addAttribute("car", new CarDTO());
        model.addAttribute("pageTitle", "Adicionar Novo Carro - CarStore");
        model.addAttribute("action", "create");
        return "car-form";
    }

    @PostMapping("/cars")
    public String createCar(@Valid @ModelAttribute CarDTO car, 
                           BindingResult bindingResult, 
                           Model model,
                           RedirectAttributes redirectAttributes) {
        
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Adicionar Novo Carro - CarStore");
            model.addAttribute("action", "create");
            return "car-form";
        }

        try {
            carService.save(car);
            redirectAttributes.addFlashAttribute("success", 
                "Carro '" + car.getName() + "' adicionado com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", 
                "Erro ao adicionar o carro: " + e.getMessage());
        }

        return "redirect:/admin/cars";
    }

    @GetMapping("/cars/edit/{id}")
    public String editCarForm(@PathVariable String id, Model model, RedirectAttributes redirectAttributes) {
        try {
            CarDTO car = carService.findById(id);
            if (car != null) {
                model.addAttribute("car", car);
                model.addAttribute("pageTitle", "Editar Carro - " + car.getName());
                model.addAttribute("action", "edit");
                return "car-form";
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Carro não encontrado");
        }
        return "redirect:/admin/cars";
    }

    @PostMapping("/cars/update/{id}")
    public String updateCar(@PathVariable String id,
                           @Valid @ModelAttribute CarDTO car,
                           BindingResult bindingResult,
                           Model model,
                           RedirectAttributes redirectAttributes) {
        
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Editar Carro - " + car.getName());
            model.addAttribute("action", "edit");
            return "car-form";
        }

        try {
            carService.update(id, car);
            redirectAttributes.addFlashAttribute("success", 
                "Carro '" + car.getName() + "' atualizado com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", 
                "Erro ao atualizar o carro: " + e.getMessage());
        }

        return "redirect:/admin/cars";
    }

    @PostMapping("/cars/delete/{id}")
    public String deleteCar(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            CarDTO car = carService.findById(id);
            if (car != null) {
                carService.deleteById(id);
                redirectAttributes.addFlashAttribute("success", 
                    "Carro '" + car.getName() + "' excluído com sucesso!");
            } else {
                redirectAttributes.addFlashAttribute("error", "Carro não encontrado");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", 
                "Erro ao excluir o carro: " + e.getMessage());
        }

        return "redirect:/admin/cars";
    }
}