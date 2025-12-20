package com.MariaPerozo.Recetas.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MariaPerozo.Recetas.RecetaDTO.RecetaDTO;
import com.MariaPerozo.Recetas.Service.RecetaService;

@RestController
@RequestMapping("/v1/api/recetas")
public class RecetaController {
	
	@Autowired
	RecetaService service; 
	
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
	
	@PostMapping("/crear")
	public ResponseEntity<?> postReceta(@RequestBody RecetaDTO dto, Errors errors){
		return ResponseEntity.ok(dto);
	}

}
