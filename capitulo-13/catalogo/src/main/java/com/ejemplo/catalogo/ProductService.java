// Apartado 13.2.1: @Cacheable, @CachePut y @CacheEvict
package com.ejemplo.catalogo;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
  private final ProductRepository repo;
  public ProductService(ProductRepository r) {
    this.repo = r;
  }
  @Cacheable("products")
  public Product findById(Long id) {
    return repo.findById(id).orElseThrow();
  }
  @CachePut(value="products", key="#p.id")
  public Product save(Product p) {
    return repo.save(p);
  }
  @CacheEvict(value="products", key="#id")
  public void delete(Long id) {
    repo.deleteById(id);
  }
}
