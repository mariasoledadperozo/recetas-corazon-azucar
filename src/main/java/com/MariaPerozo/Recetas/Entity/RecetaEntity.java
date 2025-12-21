package com.MariaPerozo.Recetas.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity (name = "receta")
@Table (name = "recetas")
public class RecetaEntity {
	
	@Column (name = "id_receta")
	@Id 
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private Long id_receta;
	
	@Column (name = "titulo_receta")
	@NotBlank (message = "El titulo no puede estar vacio")
	private String titulo_receta; 
	
	@Column (name = "ingredientes_receta")
	@NotBlank (message = "Los ingredientes no pueden estar vacios")
	private String ingredientes_receta; 
	
	@Column (name = "desc_receta")
	@NotBlank(message = "La descripcion no puede estar vacia")
	private String desc_receta;
	
	@Column (name = "idioma_receta")
	@NotBlank(message = "El idioma no puede estar vacio")
	private String idioma_receta; 
	
	@Column (name = "etiquetas_receta")
	@NotBlank(message = "La etiquetas no pueden estar vacias")
	private String etiquetas_receta;
	
	@Column (name = "dificultad_receta")
	@NotBlank(message = "La dificultad no puede estar vacia")
	private String dificultad_receta;
	
	@Column (name = "foto_receta")
	@NotBlank (message = "La foto no puede estar vacia")
	private String foto_receta;
	
	public RecetaEntity() {
	}

	public RecetaEntity(long id_receta, @NotBlank(message = "El titulo no puede estar vacio") String titulo_receta,
			@NotBlank(message = "Los ingredientes no pueden estar vacios") String ingredientes_receta,
			@NotBlank(message = "La descripcion no puede estar vacia") String desc_receta,
			@NotBlank(message = "El idioma no puede estar vacio") String idioma_receta,
			@NotBlank(message = "La etiquetas no pueden estar vacias") String etiquetas_receta,
			@NotBlank(message = "La dificultad no puede estar vacia") String dificultad_receta,
			@NotBlank(message = "La foto no puede estar vacia") String foto_receta) {
		this.id_receta = id_receta;
		this.titulo_receta = titulo_receta;
		this.ingredientes_receta = ingredientes_receta;
		this.desc_receta = desc_receta;
		this.idioma_receta = idioma_receta;
		this.etiquetas_receta = etiquetas_receta;
		this.dificultad_receta = dificultad_receta;
		this.foto_receta = foto_receta;
	}

	public long getId_receta() {
		return id_receta;
	}

	public void setId_receta(long id_receta) {
		this.id_receta = id_receta;
	}

	public String getTitulo_receta() {
		return titulo_receta;
	}

	public void setTitulo_receta(String titulo_receta) {
		this.titulo_receta = titulo_receta;
	}

	public String getIngredientes_receta() {
		return ingredientes_receta;
	}

	public void setIngredientes_receta(String ingredientes_receta) {
		this.ingredientes_receta = ingredientes_receta;
	}

	public String getDesc_receta() {
		return desc_receta;
	}

	public void setDesc_receta(String desc_receta) {
		this.desc_receta = desc_receta;
	}

	public String getIdioma_receta() {
		return idioma_receta;
	}

	public void setIdioma_receta(String idioma_receta) {
		this.idioma_receta = idioma_receta;
	}

	public String getEtiquetas_receta() {
		return etiquetas_receta;
	}

	public void setEtiquetas_receta(String etiquetas_receta) {
		this.etiquetas_receta = etiquetas_receta;
	}

	public String getDificultad_receta() {
		return dificultad_receta;
	}

	public void setDificultad_receta(String dificultad_receta) {
		this.dificultad_receta = dificultad_receta;
	}

	public String getFoto_receta() {
		return foto_receta;
	}

	public void setFoto_receta(String foto_receta) {
		this.foto_receta = foto_receta;
	}
	
	

	
	

}
