package com.janu.springproject.performance.controller;

import com.janu.springproject.performance.model.Performance;
import com.janu.springproject.performance.service.PerformanceService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/performance")
public class PerformanceController {
    @Autowired
    private PerformanceService performanceService;

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("performance", new Performance());
        return "addPerformance";
    }

    @PostMapping("/add")
    public String addPerformance(@Valid @ModelAttribute Performance performance, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "addPerformance";
        }
        performanceService.savePerformance(performance);
        return "redirect:/performance/viewDashboard";
    }

    @GetMapping("/viewDashboard")
    public String viewDashboard(Model model) {
        model.addAttribute("performances", performanceService.getAllPerformances());
        return "dashboardView";
    }

    @GetMapping("/")
    public String index() {
        return "index"; // Ensure this matches your view name
    }

    @GetMapping("/viewDetailsForm")
    public String showViewDetailsForm() {
        return "viewDetailsForm"; // Ensure this view exists
    }

    @GetMapping("/viewDetails")
    public String viewDetails(@RequestParam int id, Model model) {
        Optional<Performance> performance = performanceService.getPerformanceById(id);
        if (performance.isPresent()) {
            model.addAttribute("performance", performance.get());
            return "performanceDetails"; // Ensure this view exists
        } else {
            return "redirect:/performance/add";
        }
    }

    @GetMapping("/delete/{id}")
    public String deletePerformance(@PathVariable int id) {
        performanceService.deletePerformanceById(id);
        return "redirect:/performance/viewDashboard";
    }
}