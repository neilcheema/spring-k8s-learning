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

import data.entity.Vendor;
import data.repository.VendorRepository;
import jakarta.validation.Valid;
import web.exception.ExceptionUtil;

@RestController
@RequestMapping("vendors")
public class VendorController {
  private final VendorRepository vendorRepository;

  public VendorController(VendorRepository vendorRepository) {
    this.vendorRepository = vendorRepository;
  }

  @GetMapping
  public Iterable<Vendor> getAllVendors(@RequestParam(required = false) String email) {
    if (StringUtils.hasLength(email)) {
      return this.vendorRepository.findByEmail(email).stream().toList();
    }
    return this.vendorRepository.findAll();
  }

  @GetMapping("/{id}")
  public Vendor getVendor(@PathVariable UUID id) {
    return this.vendorRepository.findById(id)
        .orElseThrow(() -> ExceptionUtil.notFound("Vendor", id));
  }

  @PostMapping
  public ResponseEntity<Vendor> createVendor(@Valid @RequestBody Vendor vendor) {
    vendor.setVendorId(null); // the database ID is always generated here
    Vendor saved = this.vendorRepository.save(vendor);
    return ResponseEntity.created(URI.create("/vendors/" + saved.getVendorId())).body(saved);
  }

  @PutMapping("/{id}")
  public Vendor updateVendor(@PathVariable UUID id, @Valid @RequestBody Vendor vendor) {
    if (vendor.getVendorId() != null && !vendor.getVendorId().equals(id)) {
      throw ExceptionUtil.badRequest("The ID in the body does not match the ID in the URL");
    }
    getVendor(id); // 404 if it does not exist
    vendor.setVendorId(id);
    return this.vendorRepository.save(vendor);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void deleteVendor(@PathVariable UUID id) {
    this.vendorRepository.delete(getVendor(id));
  }
}
