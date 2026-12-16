package com.petmatch.mini.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.petmatch.mini.dto.RegistrationForm;
import com.petmatch.mini.exception.DuplicateEmailException;
import com.petmatch.mini.service.RegistrationService;

import jakarta.validation.Valid;

@Controller
public class RegistrationController {

    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        if (!model.containsAttribute("registrationForm")) {
            model.addAttribute("registrationForm", new RegistrationForm());
        }
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(
        @Valid @ModelAttribute("registrationForm") RegistrationForm form,
        BindingResult bindingResult,
        RedirectAttributes redirectAttributes
    ) {
        if (bindingResult.hasErrors()) {
            return "auth/register";
        }

        try {
            registrationService.register(form);
        } catch (DuplicateEmailException ex) {
            bindingResult.rejectValue("email", "duplicate", ex.getMessage());
            return "auth/register";
        } catch (IllegalArgumentException ex) {
            bindingResult.rejectValue("confirmPassword", "mismatch", ex.getMessage());
            return "auth/register";
        }

        redirectAttributes.addFlashAttribute(
            "successMessage",
            "Cuenta creada correctamente. Ya puedes iniciar sesión."
        );
        return "redirect:/login?registered";
    }
}