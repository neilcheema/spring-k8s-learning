package data.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import lombok.Data;

@Entity
@Table(name = "customers")
@Data

public class Customer {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID CustomerId;
  @NotBlank
  private String firstName;
  @NotBlank
  private String lastName;
  @Column(unique = true)
  @NotBlank
  @Email
  private String email;
  private String phone;
  private String address;
}
