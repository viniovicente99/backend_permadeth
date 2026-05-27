package com.permadeth.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.permadeth.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, UUID>{
	
	public List<Categoria> findAllByDescriptionContainingIgnoreCase(String description);

}
