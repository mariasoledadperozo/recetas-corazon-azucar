package com.MariaPerozo.Recetas.RecetaMapping;

import com.MariaPerozo.Recetas.Entity.RecetaEntity;
import com.MariaPerozo.Recetas.RecetaDTO.RecetaDTO;


public class RecetaMapping {
	
	public RecetaDTO fromEntityToDTO(RecetaEntity entity) {
		RecetaDTO dto = new RecetaDTO();
		
		dto.setIdReceta(entity.getIdReceta());
		dto.setTituloReceta(entity.getTituloReceta());
		dto.setIngredientesReceta(entity.getIngredientesReceta());
		dto.setDescReceta(entity.getDescReceta());
		dto.setIdiomaReceta(entity.getIdiomaReceta());
		dto.setEtiquetasReceta(entity.getEtiquetasReceta());
		dto.setDificultadReceta(entity.getDificultadReceta());
		dto.setFotoReceta(entity.getFotoReceta());
		
		return dto;
	}

	
	public RecetaEntity fromDTOtoEntity(RecetaDTO dto) {
	    RecetaEntity entity = new RecetaEntity();

	    entity.setTituloReceta(dto.getTituloReceta());
	    entity.setIngredientesReceta(dto.getIngredientesReceta());
	    entity.setDescReceta(dto.getDescReceta());
	    entity.setIdiomaReceta(dto.getIdiomaReceta());
	    entity.setEtiquetasReceta(dto.getEtiquetasReceta());
	    entity.setDificultadReceta(dto.getDificultadReceta());
	    entity.setFotoReceta(dto.getFotoReceta());


	    return entity;
	}
	
}
