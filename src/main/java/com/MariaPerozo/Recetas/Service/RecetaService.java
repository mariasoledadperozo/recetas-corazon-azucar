package com.MariaPerozo.Recetas.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
		
		RecetaDTO response = mapping.fromEntityToDTO(entity);
		return response; 
	}
	
	public RecetaDTO getRecetaByTitulo(String titulo) {
		RecetaEntity entity = repo.findByTitulo(titulo); 
		
		if (entity == null) return null;
		RecetaDTO dto = mapping.fromEntityToDTO(entity); 
		return dto; 
	}
	
	public RecetaDTO getRecetaById(Long id) {
	    RecetaEntity entity = repo.findById(id).orElse(null);
	    if (entity == null) return null;
	    return mapping.fromEntityToDTO(entity);
	}

}
