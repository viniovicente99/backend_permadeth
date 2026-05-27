package com.permadeth.controller;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.permadeth.model.Categoria;
import com.permadeth.repository.CategoriaRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/categories")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class CategoriaController {

	@Autowired
	private CategoriaRepository categoriaRepository;

	@GetMapping
	public ResponseEntity<List<Categoria>> getAll() {
		return ResponseEntity.ok(categoriaRepository.findAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Categoria> findById(@PathVariable UUID id) {
		return categoriaRepository.findById(id).map(res -> ResponseEntity.ok(res))
				.orElse(ResponseEntity.notFound().build());
	}

	@GetMapping("/description/{description}")
	public ResponseEntity<List<Categoria>> findByName(@PathVariable String description) {
		return ResponseEntity.ok(categoriaRepository.findAllByDescriptionContainingIgnoreCase(description));

	}

	@PostMapping
	public ResponseEntity<Categoria> addProduct(@Valid @RequestBody Categoria categoria) {

		categoria.setId(null);

		return ResponseEntity.ok().body(categoriaRepository.save(categoria));
	}

	@PutMapping("/{id}")
	public ResponseEntity<Categoria> editProduct(@PathVariable UUID id, @Valid @RequestBody Categoria categoria) {

		return categoriaRepository.findById(id).map(existing -> {

			existing.setDescription(categoria.getDescription());

			return ResponseEntity.ok().body(categoriaRepository.save(existing));

		}).orElse(ResponseEntity.notFound().build());

	}
	
	@DeleteMapping("/{id}")
	public void delete(@PathVariable UUID id) {

		Optional<Categoria> categoria = categoriaRepository.findById(id);

		if (categoria.isEmpty()) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}

		categoriaRepository.deleteById(id);
		;
	}

}
