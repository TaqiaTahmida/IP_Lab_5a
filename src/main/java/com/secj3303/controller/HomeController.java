package com.secj3303.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.secj3303.model.Person;

@Controller
public class HomeController {

    // ✅ BMI page (sample person)
    @GetMapping("/bmi")
    public String bmi(Model model) {
        Person person = new Person("Ahmad", 2001, 65, 1.70);
        model.addAttribute("person", person);
        return "bmi"; // maps to /WEB-INF/templates/bmi.html
    }

    // ✅ BMI form page
    @GetMapping("/bmi/form")
    public String bmiForm() {
        return "bmi_form"; // maps to /WEB-INF/templates/bmi_form.html
    }

    // ✅ Handle form submission (POST)
    @PostMapping("/bmi")
    public String calculateBmi(@RequestParam("name") String name,
                               @RequestParam("weight") double weight,
                               @RequestParam("height") double height,
                               Model model) {
        Person person = new Person(name, 2000, weight, height); // yob dummy for now
        model.addAttribute("person", person);
        return "bmi"; // reuse bmi.html to show result
    }

    // ✅ BMI result page (Lab Exercise 3)
    @GetMapping("/bmi/result")
    public String bmiResult(Model model) {
        model.addAttribute("name", "Ali");
        model.addAttribute("age", 24);

        double weight = 70;
        double height = 1.75;
        double bmiValue = weight / (height * height);
        String bmiCategory = (bmiValue < 18.5) ? "Underweight"
                           : (bmiValue < 25) ? "Normal"
                           : (bmiValue < 30) ? "Overweight"
                           : "Obese";

        model.addAttribute("bmiValue", bmiValue);
        model.addAttribute("bmiCategory", bmiCategory);

        return "bmi_result"; // maps to /WEB-INF/templates/bmi_result.html
    }

    // ✅ Profile page
    @GetMapping("/profile")
    public String profile(Model model) {
        Person profile = new Person("Siti", 2002, 55, 1.60);
        model.addAttribute("profile", profile);
        return "profile"; // maps to /WEB-INF/templates/profile.html
    }

    // ✅ Dashboard page (optional)
    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard"; // maps to /WEB-INF/templates/dashboard.html
    }
}
