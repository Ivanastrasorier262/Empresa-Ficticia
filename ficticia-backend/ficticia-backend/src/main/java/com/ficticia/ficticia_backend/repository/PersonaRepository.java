package com.ficticia.ficticia_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ficticia.ficticia_backend.model.Persona;

public interface PersonaRepository extends JpaRepository<Persona, Integer> {
}