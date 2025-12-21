package com.MariaPerozo.Recetas.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.MariaPerozo.Recetas.Entity.RecetaEntity;

@Repository
public interface RecetaRepository extends JpaRepository<RecetaEntity, Long> {
	@Query(value = "SELECT * FROM recetas WHERE titulo_receta = :titulo", nativeQuery = true)
	RecetaEntity findByTitulo(String titulo); 	
}
