package com.ecommerce.product.service;


import com.ecommerce.product.dtos.ProductRequest;
import com.ecommerce.product.dtos.ProductResponse;
import com.ecommerce.product.model.Product;
import com.ecommerce.product.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

	private final ProductRepository productRepository;
	
	public ProductResponse createProduct(ProductRequest productRequest) {		
		Product product = new Product();
		updateProductFromRequest(product, productRequest);
		Product savedProduct =  productRepository.save(product);
		return mapToProductResponse(savedProduct);
	}
	
	
	public Optional<ProductResponse> updateProduct(Long id, ProductRequest productRequest) {
		return productRepository.findById(id)
			.map(existingProduct -> {
				updateProductFromRequest(existingProduct, productRequest);
				Product savedProduct = productRepository.save(existingProduct);
				return mapToProductResponse(savedProduct);
			});
	}
	
	
	public List<ProductResponse> getAllProducts() {
		return productRepository.findByActiveTrue().stream()
				.map(this::mapToProductResponse)
				.collect(Collectors.toList());
	}
	
	
	public boolean deleteProduct(Long id) {
		return productRepository.findById(id)
				.map(product -> {
					product.setActive(false);
					productRepository.save(product);
					return true;
				}).orElse(false);
	}
	
	
	
	private ProductResponse mapToProductResponse(Product product) {
		ProductResponse response = new ProductResponse();
		response.setId(String.valueOf(product.getId()));
		response.setName(product.getName());
		response.setActive(product.getActive());
		response.setCategory(product.getCategory());
		response.setDescription(product.getDescription());
		response.setPrice(product.getPrice());
		response.setImageUrl(product.getImageUrl());
		response.setStockQuantity(product.getStockQuantity());
		return response;
	}
	
	
	private void updateProductFromRequest(Product product, ProductRequest request) {	
		product.setName(request.getName());
		product.setCategory(request.getCategory());
		product.setDescription(request.getDescription());
		product.setPrice(request.getPrice());
		product.setImageUrl(request.getImageUrl());
		product.setStockQuantity(request.getStockQuantity());
	}


	public List<ProductResponse> searchProduct(String keyword) {
		return productRepository.searchProducts(keyword).stream()
				.map(this::mapToProductResponse)
				.collect(Collectors.toList());
				
	
	}


	


	

	
	
	

}
