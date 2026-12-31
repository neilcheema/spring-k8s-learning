package web;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import data.repository.VendorRepository;
import data.entity.Vendor;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("vendors")
@Slf4j

public class VendorController {
  private final VendorRepository vendorRepository;

  public VendorController(VendorRepository vendorRepository) {
    super();
    this.vendorRepository = vendorRepository;
  }

  @GetMapping
  public Iterable<Vendor> getAllCustomers(@RequestParam(required = false) String email) {
    if (StringUtils.hasLength(email)) {
      List<Vendor> vendors = new ArrayList<>();
      Optional<Vendor> vendor = this.vendorRepository.findByEmail(email);
      if (vendor.isPresent()) {
        vendors.add(vendor.get());
      }
      return vendors;
    }
    return this.vendorRepository.findAll();
  }
}
