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
	private int id_receta;
	
	@Column (name = "titulo_receta")
	@NotBlank (message = "el titulo no puede estar vacio")
	private String titulo_receta; 
	
	@Column (name = "ingredientes_receta")
	private String ingredientes_receta; 
	
	@Column (name = "desc_receta")
	private String desc_receta;
	
	@Column (name = "idioma_receta")
	private String idioma_receta; 
	
	@Column (name = "etiquetas_receta")
	private String etiquetas_receta;
	
	@Column (name = "dificultad_receta")
	private String dificultad_receta;
	
	@Column (name = "foto_receta")
	private String foto_receta;
	
	public RecetaEntity() {
	}

	public RecetaEntity(int id_receta, String titulo_receta, String ingredientes_receta, String desc_receta,
			String idioma_receta, String etiquetas_receta, String dificultad_receta, String foto_receta) {
		this.id_receta = id_receta;
		this.titulo_receta = titulo_receta;
		this.ingredientes_receta = ingredientes_receta;
		this.desc_receta = desc_receta;
		this.idioma_receta = idioma_receta;
		this.etiquetas_receta = etiquetas_receta;
		this.dificultad_receta = dificultad_receta;
		this.foto_receta = foto_receta;
	}

	public int getId_receta() {
		return id_receta;
	}

	public void setId_receta(int id_receta) {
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
