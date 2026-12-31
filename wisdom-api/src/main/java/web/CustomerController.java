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

import data.entity.Customer;
import data.repository.CustomerRepository;
import jakarta.validation.Valid;
import web.exception.ExceptionUtil;

@RestController
@RequestMapping("customers")
public class CustomerController {
  private final CustomerRepository customerRepository;

  public CustomerController(CustomerRepository customerRepository) {
    this.customerRepository = customerRepository;
  }

  @GetMapping
  public Iterable<Customer> getAllCustomers(@RequestParam(required = false) String email) {
    if (StringUtils.hasLength(email)) {
      return this.customerRepository.findByEmail(email).stream().toList();
    }
    return this.customerRepository.findAll();
  }

  @GetMapping("/{id}")
  public Customer getCustomer(@PathVariable UUID id) {
    return this.customerRepository.findById(id)
        .orElseThrow(() -> ExceptionUtil.notFound("Customer", id));
  }

  @PostMapping
  public ResponseEntity<Customer> createCustomer(@Valid @RequestBody Customer customer) {
    customer.setCustomerId(null); // the database ID is always generated here
    Customer saved = this.customerRepository.save(customer);
    return ResponseEntity.created(URI.create("/customers/" + saved.getCustomerId())).body(saved);
  }

  @PutMapping("/{id}")
  public Customer updateCustomer(@PathVariable UUID id, @Valid @RequestBody Customer customer) {
    if (customer.getCustomerId() != null && !customer.getCustomerId().equals(id)) {
      throw ExceptionUtil.badRequest("The ID in the body does not match the ID in the URL");
    }
    getCustomer(id); // 404 if it does not exist
    customer.setCustomerId(id);
    return this.customerRepository.save(customer);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void deleteCustomer(@PathVariable UUID id) {
    this.customerRepository.delete(getCustomer(id));
  }
}
