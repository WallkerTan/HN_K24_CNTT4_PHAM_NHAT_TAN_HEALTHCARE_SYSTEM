package com.example.shp.controller;

import com.example.shp.dto.DoctorDTO;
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
    private final CurrentPersonImpl currentPersonService;
    private final AppointmentImpl appointmentService;
    private final PersonImpl personService;

    // =========================
    // HOME
    // =========================
    @GetMapping
    public String home(Model model) {
        Person p = currentPersonService.getCurrentPerson();

        if (p instanceof Patient) {
            model.addAttribute("department", departmentService.findAll());
            model.addAttribute("newAppointment", new Appointment());
            model.addAttribute("PagePatient", 0);
            model.addAttribute("currentPerson", p);
            model.addAttribute("Appointments",
                    appointmentService.getAppointmentsByPatient(patientService.findById(p.getId())));

            return "redirect:/dashboard/patient";
        }

        model.addAttribute("showform", 0);
        return "Auth/ChoseRole";
    }

    // =========================
    // LOGOUT
    // =========================
    @GetMapping("/logout")
    public String logout() {
        currentPersonService.logout();
        return "redirect:/";
    }

    // =========================
    // LOGIN - PATIENT
    // =========================
    @GetMapping("/login/patient")
    public String loginPatientForm(Model model) {
        model.addAttribute("showform", 1);
        return "Auth/ChoseRole";
    }

    @PostMapping("/login/patient")
    public String loginPatient(@RequestParam String username,
                               @RequestParam String password,
                               RedirectAttributes redirectAttributes) {

        if (username.isEmpty() || password.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "không được để trống");
            redirectAttributes.addFlashAttribute("showform", 1);
            return "redirect:/login/patient";
        }

        Patient p = patientService.LoginPatient(username, password);

        if (p == null || p.getRole() != Role.patient) {
            redirectAttributes.addFlashAttribute("errorMessage", "thông tin không chính xác");
            redirectAttributes.addFlashAttribute("showform", 1);
            return "redirect:/login/patient";
        }

        currentPersonService.login(p);
        return "redirect:/dashboard/patient";
    }

    // =========================
    // LOGIN - DOCTOR
    // =========================
    @GetMapping("/login/doctor")
    public String loginDoctorForm(Model model) {
        model.addAttribute("showform", 2);
        return "Auth/ChoseRole";
    }

    @PostMapping("/login/doctor")
    public String loginDoctor(@RequestParam String username,
                              @RequestParam String password,
                              RedirectAttributes redirectAttributes) {

        if (username.isEmpty() || password.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "không được để trống");
            redirectAttributes.addFlashAttribute("showform", 2);
            return "redirect:/login/doctor";
        }

        Doctor d = doctorService.loginDoctor(username, password);

        if (d == null || d.getRole() != Role.doctor) {
            redirectAttributes.addFlashAttribute("errorMessage", "thông tin không chính xác");
            redirectAttributes.addFlashAttribute("showform", 2);
            return "redirect:/login/doctor";
        }

        currentPersonService.login(d);
        return "redirect:/dashboard/doctor";
    }

    // =========================
    // LOGIN - ADMIN (UI only)
    // =========================
    @GetMapping("/login/admin")
    public String loginAdmin(Model model) {
        model.addAttribute("showform", 3);
        return "Auth/ChoseRole";
    }

    // =========================
    // REGISTER - PATIENT
    // =========================
    @GetMapping("/register/patient")
    public String registerPatientForm(Model model) {
        model.addAttribute("formObject", new PatientDTO());
        model.addAttribute("showform", 4);
        return "Auth/ChoseRole";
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

        if(personService.checkEmail(email)) {
            redirectAttributes.addFlashAttribute("formObject",patientDTO);
            redirectAttributes.addFlashAttribute("emailMessage","email đã được sử dụng");
            redirectAttributes.addFlashAttribute("showform", 4);
            return "redirect:/register/patient";
        }

        if(!Function.isValidPassword(password)) {
            redirectAttributes.addFlashAttribute("formObject",patientDTO);
            redirectAttributes.addFlashAttribute("passwordMessage","8 ki tu, 1 hoa, 1 thuong, 1 ki tu dac biet");
            redirectAttributes.addFlashAttribute("showform", 4);
            return "redirect:/register/patient";
        }
        patientDTO.setStatus(StatusPerson.active);
        patientDTO.setFullName(username);
        patientDTO.setBalance(0.0);
        patientDTO.setRole(Role.patient);
        patientService.save(patientDTO);
        return "redirect:/login/patient";
    }

    // =========================
    // REGISTER - DOCTOR
    // =========================
    @GetMapping("/register/doctor")
    public String registerDoctorForm(Model model) {
        model.addAttribute("department", departmentService.findAll());
        model.addAttribute("formObject", new DoctorDTO());
        model.addAttribute("showform", 5);
        return "Auth/ChoseRole";
    }

    @PostMapping("/register/doctor")
    public String registerDoctor(
                                @Valid
                                @RequestParam("username") String username,
                                @RequestParam("email") String email,
                                @RequestParam("password") String password,
                                @RequestParam("departmentId") String departmentId,
                                @RequestParam("education") String education,
                                @RequestParam("experience") String experience,
                                @ModelAttribute DoctorDTO doctorDTO,
                                RedirectAttributes redirectAttributes) {

        if (username.isEmpty()
                || email.isEmpty()
                || password.isEmpty()
                || departmentId.isEmpty()
                || education.isEmpty()
                || experience.isEmpty()
        ) {

            redirectAttributes.addFlashAttribute("formObject", doctorDTO);
            redirectAttributes.addFlashAttribute("errorMessage", "thông tin không được để trống");
            redirectAttributes.addFlashAttribute("showform", 5);
            return "redirect:/register/doctor";
        }

        if (!Function.isValidEmail(doctorDTO.getEmail())) {
            redirectAttributes.addFlashAttribute("formObject", doctorDTO);
            redirectAttributes.addFlashAttribute("emailMessage", "email không hợp lệ");
            redirectAttributes.addFlashAttribute("showform", 5);
            return "redirect:/register/doctor";
        }

        if (!personService.checkEmail(doctorDTO.getEmail())) {
            redirectAttributes.addFlashAttribute("formObject", doctorDTO);
            redirectAttributes.addFlashAttribute("emailMessage", "email đã đưuọc sử dụng");
            redirectAttributes.addFlashAttribute("showform", 5);
            return "redirect:/register/doctor";
        }
        if (!Function.isValidPassword(doctorDTO.getPassword())) {
            redirectAttributes.addFlashAttribute("formObject", doctorDTO);
            redirectAttributes.addFlashAttribute("passwordMessage",
                    "8 kí tự, 1 hoa, 1 thường, 1 kí tự đặc biệt");
            redirectAttributes.addFlashAttribute("showform", 5);
            return "redirect:/register/doctor";
        }
        doctorDTO.setEducation(education);
        doctorDTO.setExperience(experience);
        doctorDTO.setFullName(username);
        doctorDTO.setBalance(0.0);
        doctorDTO.setRole(Role.doctor);
        doctorService.saveDoctor(doctorDTO);

        return "redirect:/login/doctor";
    }

    // =========================
    // DASHBOARD - PATIENT
    // =========================
    @GetMapping("/dashboard/patient")
    public String dashboardPatient(Model model) {

        Person currentPerson = currentPersonService.getCurrentPerson();

        if (currentPerson == null) {
            return "redirect:/login/patient";
        }

        Patient p = patientService.findById(currentPerson.getId());

        Appointment ap = new Appointment();
        ap.setPatient(p);

        model.addAttribute("department", departmentService.findAll());
        model.addAttribute("newAppointment", ap);
        model.addAttribute("PagePatient", 0);
        model.addAttribute("currentPerson", currentPerson);
        model.addAttribute("Appointments",
                appointmentService.getAppointmentsByPatient(p));

        return "PatientDashboard";
    }
    @GetMapping("/dashboard/doctor")
    public String dashboardDoctor(Model model) {
        return "DoctorDashboard";
    }
}