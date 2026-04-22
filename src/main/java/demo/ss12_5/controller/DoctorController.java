package demo.ss12_5.controller;

import demo.ss12_5.model.Doctor;
import demo.ss12_5.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    @Value("${hospital.name}")
    private String hospitalName;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("doctors", doctorService.findAll());
        model.addAttribute("hospitalName", hospitalName);
        return "list";
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "form";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Doctor doctor) {
        doctorService.save(doctor);
        return "redirect:/doctors";
    }

    @GetMapping("/search")
    public String search(@RequestParam String phone, Model model) {
        model.addAttribute("doctor", doctorService.findByPhone(phone));
        return "result";
    }
}