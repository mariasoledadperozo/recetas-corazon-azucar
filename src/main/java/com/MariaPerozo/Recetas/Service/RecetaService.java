package com.MariaPerozo.Recetas.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MariaPerozo.Recetas.Entity.RecetaEntity;
import com.MariaPerozo.Recetas.RecetaDTO.RecetaDTO;
import com.MariaPerozo.Recetas.RecetaMapping.RecetaMapping;
import com.MariaPerozo.Recetas.Repository.RecetaRepository;

@Service
public class RecetaService {
	
	@Autowired
	RecetaRepository repo;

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

}
