package data.repository;

import java.util.UUID;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import data.entity.Service;

public interface ServiceRepository extends JpaRepository<Service, UUID> {
  Optional<Service> findByName(String name);

}
