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
@Table(name = "vendors")
@Data
public class Vendor {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID VendorId;
  @Column(name = "name")
  @NotBlank
  private String vendorName;
  private String contact;
  @Column(unique = true)
  @Email
  private String email;
  private String phone;
  private String address;
}
