package com.permadeth.model;

import java.math.BigDecimal;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "produtos")
public class Produto {
	
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	
	@NotBlank
	@Column(unique = true)
	@Size(min = 5, max = 25, message = "O atributo sku deve conter no mínimo 5 caracteres e no máximo 25.")
	private String sku;
	
	@NotBlank
	@Column(unique = true)
	@Size(min = 5, max = 20, message = "O atributo gtin deve conter no mínimo 5 caracteres e no máximo 20.")
	private String gtin;
	
	@NotBlank
	@Size(min = 3, max = 255, message = "O atributo nome deve conter no mínimo 3 caracteres e no máximo 255.")
	private String name;
	
	@Min(1)
	@Max(999999)
	private int stock;
	
	@NotNull
	@DecimalMin("0.01")
	@DecimalMax("9999999.99")
	private BigDecimal price;
	
	@ManyToOne
	@JsonIgnoreProperties("produto")
	private Categoria categoria;

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getSku() {
		return sku;
	}

	public void setSku(String sku) {
		this.sku = sku;
	}

	public String getGtin() {
		return gtin;
	}

	public void setGtin(String gtin) {
		this.gtin = gtin;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}
	
	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoia(Categoria categoria) {
		this.categoria = categoria;
	}
	
	

}
