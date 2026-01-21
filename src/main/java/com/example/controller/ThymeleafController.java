package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.entity.Employee;
import com.example.service.EmployeeService;

@Controller
public class ThymeleafController {

    private final EmployeeService service;

    public ThymeleafController(EmployeeService service) {
        this.service = service;
    }

    
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("employees", service.getActiveEmployees());
        return "index"; // loads index.html
    }

    
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "add_employee";
    }

   
    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute Employee employee) {
        service.addEmployee(employee);
        return "redirect:/";
    }

    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("employee", service.getEmployeeById(id));
        return "edit_employee";
    }

    
    @PostMapping("/update/{id}")
    public String updateEmployee(@PathVariable Long id, @ModelAttribute Employee employee) {
        service.updateEmployee(id, employee);
        return "redirect:/";
    }

    
    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        service.deleteEmployee(id);
        return "redirect:/";
    }
}
