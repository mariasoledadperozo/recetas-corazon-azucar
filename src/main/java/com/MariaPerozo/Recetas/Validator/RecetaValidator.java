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
        if (dto.getTitulo_receta() == null || dto.getTitulo_receta().trim().isEmpty()) {
            errors.rejectValue("titulo_receta", "titulo.empty", "El título no puede estar vacío");
        } else if (dto.getTitulo_receta().length() < 3) {
            errors.rejectValue("titulo_receta", "titulo.tooShort", "El título debe tener al menos 3 caracteres");
        } else if (dto.getTitulo_receta().length() > 100) {
            errors.rejectValue("titulo_receta", "titulo.tooLong", "El título no puede superar los 100 caracteres");
        }

        // Descripción
        if (dto.getDesc_receta() == null || dto.getDesc_receta().trim().isEmpty()) {
            errors.rejectValue("desc_receta", "desc.empty", "La descripción no puede estar vacía");
        } else if (dto.getDesc_receta().length() < 10) {
            errors.rejectValue("desc_receta", "desc.tooShort", "La descripción debe tener al menos 10 caracteres");
        } else if (dto.getDesc_receta().length() > 2000) {
            errors.rejectValue("desc_receta", "desc.tooLong", "La descripción no puede superar los 2000 caracteres");
        }

        // Ingredientes
        if (dto.getIngredientes_receta() == null || dto.getIngredientes_receta().trim().isEmpty()) {
            errors.rejectValue("ingredientes_receta", "ingredientes.empty", "Los ingredientes no pueden estar vacíos");
        } else if (dto.getIngredientes_receta().length() > 1000) {
            errors.rejectValue("ingredientes_receta", "ingredientes.tooLong", "Los ingredientes no pueden superar los 1000 caracteres");
        }

        // Dificultad
        if (dto.getDificultad_receta() == null || dto.getDificultad_receta().trim().isEmpty()) {
            errors.rejectValue("dificultad_receta", "dificultad.empty", "La dificultad no puede estar vacía");
        } else if (!dto.getDificultad_receta().toLowerCase().trim().matches("(?i)facil|media|dificil")) {
            errors.rejectValue("dificultad_receta", "dificultad.invalid", "La dificultad debe ser: fácil, media o difícil");
        }

        // Etiquetas (opcional, pero no muy largas)
        if (dto.getEtiquetas_receta() != null && dto.getEtiquetas_receta().length() > 200) {
            errors.rejectValue("etiquetas_receta", "etiquetas.tooLong", "Las etiquetas no pueden superar los 200 caracteres");
        }

        // Idioma
        if (dto.getIdioma_receta() == null || dto.getIdioma_receta().trim().isEmpty()) {
            errors.rejectValue("idioma_receta", "idioma.empty", "El idioma no puede estar vacío");
        } else if (dto.getIdioma_receta().length() > 20) {
            errors.rejectValue("idioma_receta", "idioma.tooLong", "El idioma no puede superar los 20 caracteres");
        }

        // Foto (opcional)
        if (dto.getFoto_receta() != null && dto.getFoto_receta().length() > 255) {
            errors.rejectValue("foto_receta", "foto.tooLong", "La URL de la foto no puede superar los 255 caracteres");
        }
    }
}
