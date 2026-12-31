package web;

import java.net.URI;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import data.entity.Product;
import data.repository.ProductRepository;
import jakarta.validation.Valid;
import web.exception.ExceptionUtil;

@RestController
@RequestMapping("products")
public class ProductController {
  private final ProductRepository productRepository;

  public ProductController(ProductRepository productRepository) {
    this.productRepository = productRepository;
  }

  @GetMapping
  public Iterable<Product> getAllProducts(@RequestParam(required = false) String name) {
    if (StringUtils.hasLength(name)) {
      return this.productRepository.findByProductName(name).stream().toList();
    }
    return this.productRepository.findAll();
  }

  @GetMapping("/{id}")
  public Product getProduct(@PathVariable UUID id) {
    return this.productRepository.findById(id)
        .orElseThrow(() -> ExceptionUtil.notFound("Product", id));
  }

  @PostMapping
  public ResponseEntity<Product> createProduct(@Valid @RequestBody Product product) {
    product.setProductId(null); // the database ID is always generated here
    Product saved = this.productRepository.save(product);
    return ResponseEntity.created(URI.create("/products/" + saved.getProductId())).body(saved);
  }

  @PutMapping("/{id}")
  public Product updateProduct(@PathVariable UUID id, @Valid @RequestBody Product product) {
    if (product.getProductId() != null && !product.getProductId().equals(id)) {
      throw ExceptionUtil.badRequest("The ID in the body does not match the ID in the URL");
    }
    getProduct(id); // 404 if it does not exist
    product.setProductId(id);
    return this.productRepository.save(product);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void deleteProduct(@PathVariable UUID id) {
    this.productRepository.delete(getProduct(id));
  }
}
