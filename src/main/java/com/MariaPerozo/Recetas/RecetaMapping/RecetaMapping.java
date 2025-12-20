package com.MariaPerozo.Recetas.RecetaMapping;

import com.MariaPerozo.Recetas.Entity.RecetaEntity;
import com.MariaPerozo.Recetas.RecetaDTO.RecetaDTO;


public class RecetaMapping {
	
	public RecetaDTO fromEntityToDTO(RecetaEntity entity) {
		RecetaDTO dto = new RecetaDTO();
		
		dto.setId_receta(entity.getId_receta());
		dto.setTitulo_receta(entity.getTitulo_receta());
		dto.setIngredientes_receta(entity.getIngredientes_receta());
		dto.setDesc_receta(entity.getDesc_receta());
		dto.setIdioma_receta(entity.getIdioma_receta());
		dto.setEtiquetas_receta(entity.getEtiquetas_receta());
		dto.setDificultad_receta(entity.getDificultad_receta());
		dto.setFoto_receta(entity.getFoto_receta());
		
		return dto;
	}

	public RecetaEntity fromDTOtoEntity(RecetaDTO dto) {
		RecetaEntity entity = new RecetaEntity();
		
		entity.setId_receta(dto.getId_receta());
		entity.setTitulo_receta(dto.getTitulo_receta());
		entity.setIngredientes_receta(dto.getIngredientes_receta());
		entity.setDesc_receta(dto.getDificultad_receta());
		entity.setIdioma_receta(dto.getIdioma_receta());
		entity.setEtiquetas_receta(dto.getEtiquetas_receta());
		entity.setDificultad_receta(dto.getDificultad_receta());
		entity.setFoto_receta(dto.getFoto_receta());
		
		return entity; 
	}
}
