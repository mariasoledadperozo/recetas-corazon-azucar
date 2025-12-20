package com.MariaPerozo.Recetas.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.MariaPerozo.Recetas.Entity.RecetaEntity;

@Repository
public interface RecetaRepository extends JpaRepository<RecetaEntity, Integer> {

}
