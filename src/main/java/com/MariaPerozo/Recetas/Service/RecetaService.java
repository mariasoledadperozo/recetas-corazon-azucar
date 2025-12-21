package com.MariaPerozo.Recetas.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MariaPerozo.Recetas.Entity.RecetaEntity;
import com.MariaPerozo.Recetas.RecetaDTO.RecetaDTO;
import com.MariaPerozo.Recetas.RecetaMapping.RecetaMapping;
import com.MariaPerozo.Recetas.Repository.RecetaRepository;
import com.MariaPerozo.Recetas.Validator.RecetaValidator;

@Service
public class RecetaService {
	
	@Autowired
	RecetaRepository repo;

	@Autowired
	RecetaValidator validate; 
	
	RecetaMapping mapping = new RecetaMapping(); 
	
	public List<RecetaDTO> getAllRecetas(){
		List<RecetaEntity> recetas = repo.findAll(); 
		List<RecetaDTO> listaRecetas = new ArrayList<>(); 
		RecetaDTO dto = new RecetaDTO(); 
		
		for(int i = 0; i < recetas.size(); i++) {
			dto = mapping.fromEntityToDTO(recetas.get(i)); 
			listaRecetas.add(dto); 
		}
		
		return listaRecetas; 
	}
	
	public RecetaDTO postReceta(RecetaDTO dto) {
		RecetaEntity entity = mapping.fromDTOtoEntity(dto);
		entity = repo.save(entity); 
		
		return mapping.fromEntityToDTO(entity);
	}
	
	public RecetaDTO getRecetaByTitulo(String titulo) {
		RecetaEntity entity = repo.findByTituloReceta(titulo); 
		
		if (entity == null) return null;
		return mapping.fromEntityToDTO(entity); 
	}
	
	public RecetaDTO getRecetaById(Long id) {
	    RecetaEntity entity = repo.findById(id).orElse(null);
	    if (entity == null) return null;
	    return mapping.fromEntityToDTO(entity);
	}

	public RecetaDTO putRecetaById(RecetaDTO dto) {
	    RecetaEntity entity = repo.findById(dto.getIdReceta()).orElse(null); 
	    if (entity == null) return null; 
	    
	    entity.setTituloReceta(dto.getTituloReceta());
	    entity.setIngredientesReceta(dto.getIngredientesReceta());
	    entity.setDescReceta(dto.getDescReceta());
	    entity.setIdiomaReceta(dto.getIdiomaReceta());
	    entity.setEtiquetasReceta(dto.getEtiquetasReceta());
	    entity.setDificultadReceta(dto.getDificultadReceta());
	    entity.setFotoReceta(dto.getFotoReceta());
	    
	    
	    entity = repo.save(entity);
	    
	    return mapping.fromEntityToDTO(entity);
	}
	
	
	public RecetaDTO deleteRecetaById(Long id) {
		RecetaEntity entity = repo.findById(id).orElse(null); 
		if(entity == null) return null; 
		
		repo.deleteById(id);
		
		return mapping.fromEntityToDTO(entity); 
	}
	
	public List<RecetaDTO> filtrarRecetas(String etiquetas, String dificultad, String idioma) {
	    List<RecetaEntity> recetas = repo.findAll(); 

	    if(etiquetas != null && !etiquetas.isEmpty()) {
	        recetas = recetas.stream()
	                .filter(r -> r.getEtiquetasReceta().contains(etiquetas))
	                .toList();
	    }

	    if(dificultad != null && !dificultad.isEmpty()) {
	        recetas = recetas.stream()
	                .filter(r -> r.getDificultadReceta().equalsIgnoreCase(dificultad))
	                .toList();
	    }

	    if(idioma != null && !idioma.isEmpty()) {
	        recetas = recetas.stream()
	                .filter(r -> r.getIdiomaReceta().equalsIgnoreCase(idioma))
	                .toList();
	    }

	    return recetas.stream()
	            .map(mapping::fromEntityToDTO)
	            .toList();
	}

	
}
