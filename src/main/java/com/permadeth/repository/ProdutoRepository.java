package com.permadeth.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import com.permadeth.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, UUID> {
	
	public List <Produto> findAllByNameContainingIgnoreCase(String name);
	
	public List <Produto> findAllBySkuContaining(String sku);

}
