package web;

import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import data.repository.ProductRepository;
import data.entity.Product;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("products")
@Slf4j

public class ProductController {
  private final ProductRepository productRepository;

  public ProductController(ProductRepository productRepository) {
    super();
    this.productRepository = productRepository;
  }

  @GetMapping
  public Iterable<Product> getAllProducts(@RequestParam(required = false) String name) {
    if (StringUtils.hasLength(name)) {
      return this.productRepository.findByProductName(name).stream().toList();
    }
    return this.productRepository.findAll();
  }
}
