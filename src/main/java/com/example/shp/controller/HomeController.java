package com.example.shp.controller;

import com.example.shp.dto.PatientDTO;
import com.example.shp.model.*;
import com.example.shp.service.impl.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;



@Controller
@RequestMapping
@RequiredArgsConstructor
public class HomeController {
    private final DepartmentImpl departmentService;
    private final DoctorImpl doctorService;
    private final PatientImpl patientService;
    private final PersonImpl personService;
    private final CurrentPersonImpl currentPersonService;
    private final AppointmentImpl appointmentService;
    @GetMapping
    public String home(Model model) {

        model.addAttribute("showform", 0);
        return "Auth/ChoseRole";
    }

    @GetMapping("/login/patient")
    public String loginPatient(Model model) {
        model.addAttribute("showform", 1);
        return "Auth/ChoseRole";
    }
    @PostMapping("/login/patient")
    public String loginPatient(@RequestParam("username") String username,
                               @RequestParam("password") String password,
                               RedirectAttributes redirectAttributes) {
        if(username.equals("") || password.equals("")) {

            redirectAttributes.addFlashAttribute("errorMessage", "không được để trống");
            redirectAttributes.addFlashAttribute("showform", 1);

            return "redirect:/login/patient";
        }
        Patient p =  patientService.LoginPatient(username, password);
        if(p == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "thông tin không chính xác");
            redirectAttributes.addFlashAttribute("showform", 1);
            return "redirect:/login/patient";
        }
        currentPersonService.login(p);
        return "redirect:/dashboard/patient";
    }

    @PostMapping("register/patient")
    public String registerPatient(
            @Valid
            @RequestParam("username") String username,
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            @ModelAttribute PatientDTO patientDTO,
            RedirectAttributes redirectAttributes
                                  ){
        if(username.equals("") || password.equals("") ||  email.equals("")) {
            redirectAttributes.addFlashAttribute("formObject",patientDTO);
            redirectAttributes.addFlashAttribute("errorMessage","thong tin khong duoc de trong");
            //1: All, 2:username, 3:email, 4: password
            redirectAttributes.addFlashAttribute("showform", 4);
            return "redirect:/register/patient";
        }

        if(!Function.isValidEmail(email)) {
            redirectAttributes.addFlashAttribute("formObject",patientDTO);
            redirectAttributes.addFlashAttribute("emailMessage","email khong hop le");
            redirectAttributes.addFlashAttribute("showform", 4);
            return "redirect:/register/patient";
        }
        if(!Function.isValidPassword(password)) {
            redirectAttributes.addFlashAttribute("formObject",patientDTO);
            redirectAttributes.addFlashAttribute("passwordMessage","8 ki tu, 1 hoa, 1 thuong, 1 ki tu dac biet");
            redirectAttributes.addFlashAttribute("showform", 4);
            return "redirect:/register/patient";
        }
        patientDTO.setBalance(0.0);
        patientDTO.setRole(Role.patient);
        patientService.save(patientDTO);
        return "redirect:/login/patient";
    }

    @GetMapping("login/doctor")
    public String loginDoctor(Model model) {
        model.addAttribute("showform", 2);
        return "Auth/ChoseRole";
    }


    @GetMapping("login/admin")
    public String loginAdmin(Model model) {
        model.addAttribute("showform", 3);
        return "Auth/ChoseRole";
    }

    @GetMapping("register/patient")
    public String registerPatient(Model model) {
        model.addAttribute("formObject", new PatientDTO());
        model.addAttribute("showform", 4);
        return "Auth/ChoseRole";
    }

    @GetMapping("register/doctor")
    public String registerDoctoc(Model model) {
        model.addAttribute("showform", 5);
        return "Auth/ChoseRole";
    }

    @GetMapping("/dashboard/patient")
    public String dashboardPatient(Model model) {

        Person currentPerson = currentPersonService.getCurrentPerson();
        Patient p = patientService.findById(currentPerson.getId());
        Appointment ap = new Appointment();
        ap.setPatient(p);
        model.addAttribute("department", departmentService.findAll());
        model.addAttribute("newAppointment", ap);
        model.addAttribute("PagePatient", 1);
        model.addAttribute("currentPerson", currentPerson);
        model.addAttribute("Appointments", appointmentService.getAppointmentsByPatient(p));
        return "PatientDashboard";
    }

    @PostMapping("/dashboard/patient/createAppointment")
    public String createAppointment(
            @RequestParam(value = "agree", required = false) boolean agree,
            @ModelAttribute("newAppointment") Appointment newAppointment,
            Model model) {
            if(!agree) {
                
            }

    }
}
