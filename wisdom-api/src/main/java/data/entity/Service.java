package data.entity;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Entity
@Table(name = "services")
@Data
public class Service {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID serviceId;
  @Column(unique = true)
  @NotBlank
  private String name;
  @NotNull
  @PositiveOrZero
  private BigDecimal price;
}