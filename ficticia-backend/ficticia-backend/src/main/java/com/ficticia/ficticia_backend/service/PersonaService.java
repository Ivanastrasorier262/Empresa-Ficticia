package com.ficticia.ficticia_backend.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import com.ficticia.ficticia_backend.model.Persona;
import com.ficticia.ficticia_backend.repository.PersonaRepository;

@Service
public class PersonaService {

    private final PersonaRepository personaRepository;

    public PersonaService(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    public List<Persona> getAllPersonas() {
        return personaRepository.findAll();
    }

    public Optional<Persona> getPersonaById(Integer id) {
        return personaRepository.findById(id);
    }

    public Persona createPersona(Persona persona) {
        return personaRepository.save(persona);
    }

    public Persona updatePersona(Integer id, Persona personaDetails) {
        Optional<Persona> optionalPersona = personaRepository.findById(id);

        if (optionalPersona.isPresent()) {
            Persona persona = optionalPersona.get();

            // ✔ CAMBIADOS LOS NOMBRES DE MÉTODOS
            persona.setNombreCompleto(personaDetails.getNombreCompleto());
            persona.setIdentificacion(personaDetails.getIdentificacion());
            persona.setEdad(personaDetails.getEdad());
            persona.setGenero(personaDetails.getGenero());
            persona.setEstado(personaDetails.getEstado());
            persona.setManeja(personaDetails.getManeja());
            persona.setUsa_lentes(personaDetails.getUsa_lentes());
            persona.setDiabetico(personaDetails.getDiabetico());
            persona.setOtra_enfermedad(personaDetails.getOtra_enfermedad());

            return personaRepository.save(persona);
        } else {
            return null;
        }
    }

    public void deletePersona(Integer id) {
        personaRepository.deleteById(id);
    }
}
