package com.bai2.bai2.controller;

import com.bai2.bai2.model.Employee;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/employee")
public class EmployeeController {
    @GetMapping("/form")
    public String showForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "employee-form";
    }

    @PostMapping("/add")
    public String add(
            @Valid @ModelAttribute("employee") Employee emp,
            BindingResult result,
            Model model
    ) {
        if (result.hasErrors()) {
            return "employee-form";
        }

        model.addAttribute("msg", "Thêm thành công");
        return "employee-form";
    }
}