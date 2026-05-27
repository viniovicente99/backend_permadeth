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

import com.permadeth.model.Produto;
import com.permadeth.repository.CategoriaRepository;
import com.permadeth.repository.ProdutoRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/products")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ProdutoController {

	@Autowired
	private ProdutoRepository produtoRepository;
	
	@Autowired
	private CategoriaRepository categoriaRepository;

	@GetMapping
	public ResponseEntity<List<Produto>> getAll() {
		return ResponseEntity.ok(produtoRepository.findAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Produto> findById(@PathVariable UUID id) {
		return produtoRepository.findById(id).map(res -> ResponseEntity.ok(res))
				.orElse(ResponseEntity.notFound().build());
	}

	@GetMapping("/name/{name}")
	public ResponseEntity<List<Produto>> findByName(@PathVariable String name) {
		return ResponseEntity.ok(produtoRepository.findAllByNameContainingIgnoreCase(name));

	}

	@GetMapping("/sku/{sku}")
	public ResponseEntity<List<Produto>> findBySku(@PathVariable String sku) {
		return ResponseEntity.ok(produtoRepository.findAllBySkuContaining(sku));

	}

	@PostMapping
	public ResponseEntity<Produto> addProduct(@Valid @RequestBody Produto produto) {
		
		if(categoriaRepository.existsById(produto.getCategoria().getId())) {
			
			produto.setId(null);

			return ResponseEntity.ok().body(produtoRepository.save(produto));			
		}
		
		throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Categoria não existente", null);

		
	}

	@PutMapping("/{id}")
	public ResponseEntity<Produto> editProduct(@PathVariable UUID id, @Valid @RequestBody Produto produto) {

		return produtoRepository.findById(id).map(existing -> {
			
			existing.setGtin(produto.getGtin());
			existing.setSku(produto.getSku());
			existing.setName(produto.getName());
			existing.setPrice(produto.getPrice());
			existing.setStock(produto.getStock());
			existing.setCategoia(produto.getCategoria());

			return ResponseEntity.ok().body(produtoRepository.save(existing));

		}).orElse(ResponseEntity.notFound().build());

	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable UUID id) {

		Optional<Produto> produto = produtoRepository.findById(id);

		if (produto.isEmpty()) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}

		produtoRepository.deleteById(id);
		;
	}
}
