package data.repository;

import java.util.UUID;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import data.entity.Product;

public interface ProductRepository extends JpaRepository<Product, UUID> {
  Optional<Product> findByProductName(String productName);

}
