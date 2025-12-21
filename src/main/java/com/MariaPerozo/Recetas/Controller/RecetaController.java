package com.MariaPerozo.Recetas.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MariaPerozo.Recetas.RecetaDTO.RecetaDTO;
import com.MariaPerozo.Recetas.Service.RecetaService;
import com.MariaPerozo.Recetas.Validator.RecetaValidator;

@RestController
@RequestMapping("/v1/api/recetas")
public class RecetaController {
	
	@Autowired
	RecetaService service; 
	
	@Autowired
	RecetaValidator validate; 
	
	@GetMapping
	public ResponseEntity<?> getAllRecetas(){
		List<RecetaDTO> response = new ArrayList<>(); 
		try {
			response = service.getAllRecetas(); 
			
			if(response.isEmpty()) return ResponseEntity.status(200).body(null); 
		}catch(Exception e) {
			return ResponseEntity.status(500).body(e.getMessage()); 
		}
		
		return ResponseEntity.ok(response); 
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getRecetaById(@PathVariable long id) {
	    try {
	        RecetaDTO response = service.getRecetaById(id);
	        if (response == null) {
	            return ResponseEntity.status(404).body("No existe");
	        }
	        return ResponseEntity.ok(response);
	    } catch (Exception e) {
	        return ResponseEntity.status(500).body("Internal server error");
	    }
	}

	
	@PostMapping("/crear")
	public ResponseEntity<?> postReceta(@RequestBody RecetaDTO dto){
	    org.springframework.validation.BeanPropertyBindingResult errors =
	            new org.springframework.validation.BeanPropertyBindingResult(dto, "recetaDTO");
	    validate.validate(dto, errors);

	    if (errors.hasErrors()) {
	        return ResponseEntity.status(400).body(errors.getAllErrors());
	    }

	    if(service.getRecetaByTitulo(dto.getTitulo_receta()) != null) {
	        return ResponseEntity.status(409).body("Ya existe una receta con ese título");
	    }
	    

	    try {
	        RecetaDTO response = service.postReceta(dto);
	        return ResponseEntity.status(201).body(response);
	    } catch(Exception e) {
	        return ResponseEntity.status(500).body(e.getMessage());
	    }
	}


}
