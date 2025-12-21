package com.MariaPerozo.Recetas.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.MariaPerozo.Recetas.Entity.RecetaEntity;

@Repository
public interface RecetaRepository extends JpaRepository<RecetaEntity, Long> {

    RecetaEntity findByTituloReceta(String tituloReceta);

    List<RecetaEntity> findByEtiquetasRecetaContaining(String etiqueta);

    List<RecetaEntity> findByDificultadReceta(String dificultadReceta);

    List<RecetaEntity> findByIdiomaReceta(String idiomaReceta);
}
