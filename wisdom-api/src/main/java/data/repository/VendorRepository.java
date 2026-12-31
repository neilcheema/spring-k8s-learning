package data.repository;

import java.util.UUID;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import data.entity.Vendor;
public interface VendorRepository extends JpaRepository<Vendor, UUID> {
  Optional<Vendor> findByEmail(String email);

}

