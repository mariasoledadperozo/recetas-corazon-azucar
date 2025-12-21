package com.MariaPerozo.Recetas.Validator;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import com.MariaPerozo.Recetas.RecetaDTO.RecetaDTO;

@Component
public class RecetaValidator implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return RecetaDTO.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        RecetaDTO dto = (RecetaDTO) target;

        // Título
        if (dto.getTituloReceta() == null || dto.getTituloReceta().trim().isEmpty()) {
            errors.rejectValue("tituloReceta", "titulo.empty", "El título no puede estar vacío");
        } else if (dto.getTituloReceta().length() < 3) {
            errors.rejectValue("tituloReceta", "titulo.tooShort", "El título debe tener al menos 3 caracteres");
        } else if (dto.getTituloReceta().length() > 100) {
            errors.rejectValue("tituloReceta", "titulo.tooLong", "El título no puede superar los 100 caracteres");
        }

        // Descripción
        if (dto.getDescReceta() == null || dto.getDescReceta().trim().isEmpty()) {
            errors.rejectValue("descReceta", "desc.empty", "La descripción no puede estar vacía");
        } else if (dto.getDescReceta().length() < 10) {
            errors.rejectValue("descReceta", "desc.tooShort", "La descripción debe tener al menos 10 caracteres");
        } else if (dto.getDescReceta().length() > 2000) {
            errors.rejectValue("descReceta", "desc.tooLong", "La descripción no puede superar los 2000 caracteres");
        }

        // Ingredientes
        if (dto.getIngredientesReceta() == null || dto.getIngredientesReceta().trim().isEmpty()) {
            errors.rejectValue("ingredientesReceta", "ingredientes.empty", "Los ingredientes no pueden estar vacíos");
        } else if (dto.getIngredientesReceta().length() > 1000) {
            errors.rejectValue("ingredientesReceta", "ingredientes.tooLong", "Los ingredientes no pueden superar los 1000 caracteres");
        }

        // Dificultad
        if (dto.getDificultadReceta() == null || dto.getDificultadReceta().trim().isEmpty()) {
            errors.rejectValue("dificultadReceta", "dificultad.empty", "La dificultad no puede estar vacía");
        } else if (!dto.getDificultadReceta().toLowerCase().trim().matches("(?i)facil|media|dificil")) {
            errors.rejectValue("dificultadReceta", "dificultad.invalid", "La dificultad debe ser: fácil, media o difícil");
        }

        // Etiquetas (opcional, pero no muy largas)
        if (dto.getEtiquetasReceta() != null && dto.getEtiquetasReceta().length() > 200) {
            errors.rejectValue("etiquetasReceta", "etiquetas.tooLong", "Las etiquetas no pueden superar los 200 caracteres");
        }

        // Idioma
        if (dto.getIdiomaReceta() == null || dto.getIdiomaReceta().trim().isEmpty()) {
            errors.rejectValue("idiomaReceta", "idioma.empty", "El idioma no puede estar vacío");
        } else if (dto.getIdiomaReceta().length() > 20) {
            errors.rejectValue("idiomaReceta", "idioma.tooLong", "El idioma no puede superar los 20 caracteres");
        }

        // Foto (opcional)
        if (dto.getFotoReceta() != null && dto.getFotoReceta().length() > 255) {
            errors.rejectValue("fotoReceta", "foto.tooLong", "La URL de la foto no puede superar los 255 caracteres");
        }
    }
}
