package com.untec.SpringEduManager.service;

import com.untec.SpringEduManager.model.Estudiante;
import com.untec.SpringEduManager.repository.EstudianteRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final EstudianteRepository estudianteRepository;

    public CustomUserDetailsService(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Estudiante estudiante = estudianteRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + email));

        // IMPORTANTE: Aquí se asigna la autoridad tal cual viene de la base de datos
        return new User(
                estudiante.getEmail(),
                estudiante.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority(estudiante.getRol()))
        );
    }
}