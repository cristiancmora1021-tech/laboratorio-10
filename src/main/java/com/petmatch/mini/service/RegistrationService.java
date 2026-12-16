package com.petmatch.mini.service;

import java.util.Locale;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.petmatch.mini.dto.RegistrationForm;
import com.petmatch.mini.exception.DuplicateEmailException;
import com.petmatch.mini.model.AppUser;
import com.petmatch.mini.repository.AppUserRepository;

@Service
public class RegistrationService {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public RegistrationService(
        AppUserRepository appUserRepository,
        PasswordEncoder passwordEncoder
    ) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AppUser register(RegistrationForm form) {
        if (!form.getPassword().equals(form.getConfirmPassword())) {
            throw new IllegalArgumentException(
                "Las contraseñas no coinciden."
            );
        }

        if (form.getPassword().length() < 8) {
            throw new IllegalArgumentException(
                "La contraseña debe tener al menos 8 caracteres."
            );
        }

        String normalizedEmail = normalizeEmail(form.getEmail());

        if (appUserRepository.existsByEmail(normalizedEmail)) {
            throw new DuplicateEmailException(
                "Ya existe una cuenta registrada con ese correo."
            );
        }

        String displayName = form.getDisplayName() == null
            ? ""
            : form.getDisplayName().trim();

        String hash = passwordEncoder.encode(form.getPassword());

        AppUser user = new AppUser(displayName, normalizedEmail, hash);
        return appUserRepository.save(user);
    }

    private String normalizeEmail(String email) {
        if (email == null) {
            return "";
        }
        return email.trim().toLowerCase(Locale.ROOT);
    }
}