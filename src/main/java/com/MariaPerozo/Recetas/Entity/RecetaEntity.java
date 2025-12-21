package com.MariaPerozo.Recetas.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity(name = "receta")
@Table(name = "recetas")
public class RecetaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_receta")
    private Long idReceta;

    @NotBlank(message = "El titulo no puede estar vacio")
    @Column(name = "titulo_receta")
    private String tituloReceta;

    @NotBlank(message = "Los ingredientes no pueden estar vacios")
    @Column(name = "ingredientes_receta")
    private String ingredientesReceta;

    @NotBlank(message = "La descripcion no puede estar vacia")
    @Column(name = "desc_receta")
    private String descReceta;

    @NotBlank(message = "El idioma no puede estar vacio")
    @Column(name = "idioma_receta")
    private String idiomaReceta;

    @NotBlank(message = "Las etiquetas no pueden estar vacias")
    @Column(name = "etiquetas_receta")
    private String etiquetasReceta;

    @NotBlank(message = "La dificultad no puede estar vacia")
    @Column(name = "dificultad_receta")
    private String dificultadReceta;

    @NotBlank(message = "La foto no puede estar vacia")
    @Column(name = "foto_receta")
    private String fotoReceta;

    public RecetaEntity() {}

    public RecetaEntity(Long idReceta, String tituloReceta, String ingredientesReceta, String descReceta,
                        String idiomaReceta, String etiquetasReceta, String dificultadReceta, String fotoReceta) {
        this.idReceta = idReceta;
        this.tituloReceta = tituloReceta;
        this.ingredientesReceta = ingredientesReceta;
        this.descReceta = descReceta;
        this.idiomaReceta = idiomaReceta;
        this.etiquetasReceta = etiquetasReceta;
        this.dificultadReceta = dificultadReceta;
        this.fotoReceta = fotoReceta;
    }

    public Long getIdReceta() { return idReceta; }
    public void setIdReceta(Long idReceta) { this.idReceta = idReceta; }

    public String getTituloReceta() { return tituloReceta; }
    public void setTituloReceta(String tituloReceta) { this.tituloReceta = tituloReceta; }

    public String getIngredientesReceta() { return ingredientesReceta; }
    public void setIngredientesReceta(String ingredientesReceta) { this.ingredientesReceta = ingredientesReceta; }

    public String getDescReceta() { return descReceta; }
    public void setDescReceta(String descReceta) { this.descReceta = descReceta; }

    public String getIdiomaReceta() { return idiomaReceta; }
    public void setIdiomaReceta(String idiomaReceta) { this.idiomaReceta = idiomaReceta; }

    public String getEtiquetasReceta() { return etiquetasReceta; }
    public void setEtiquetasReceta(String etiquetasReceta) { this.etiquetasReceta = etiquetasReceta; }

    public String getDificultadReceta() { return dificultadReceta; }
    public void setDificultadReceta(String dificultadReceta) { this.dificultadReceta = dificultadReceta; }

    public String getFotoReceta() { return fotoReceta; }
    public void setFotoReceta(String fotoReceta) { this.fotoReceta = fotoReceta; }
}
