package com.MariaPerozo.Recetas.Validator;

import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import com.MariaPerozo.Recetas.RecetaDTO.RecetaDTO;

public class RecetaValidator implements Validator{

	@Override
	public boolean supports(Class<?> clazz) {
		return RecetaDTO.class.equals(clazz);
	}

	@Override
	public void validate(Object target, Errors errors) {
		RecetaDTO dto = 
	}

}
