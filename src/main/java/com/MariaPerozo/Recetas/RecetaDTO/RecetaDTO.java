package com.MariaPerozo.Recetas.RecetaDTO;

public class RecetaDTO {

    private Long idReceta;
    private String tituloReceta;
    private String ingredientesReceta;
    private String descReceta;
    private String idiomaReceta;
    private String etiquetasReceta;
    private String dificultadReceta;
    private String fotoReceta;

    public RecetaDTO() {}

    public RecetaDTO(Long idReceta, String tituloReceta, String ingredientesReceta, String descReceta,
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
