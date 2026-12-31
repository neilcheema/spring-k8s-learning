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

import data.entity.Service;
import data.repository.ServiceRepository;
import jakarta.validation.Valid;
import web.exception.ExceptionUtil;

@RestController
@RequestMapping("services")
public class ServiceController {
  private final ServiceRepository serviceRepository;

  public ServiceController(ServiceRepository serviceRepository) {
    this.serviceRepository = serviceRepository;
  }

  @GetMapping
  public Iterable<Service> getAllServices(@RequestParam(required = false) String name) {
    if (StringUtils.hasLength(name)) {
      return this.serviceRepository.findByName(name).stream().toList();
    }
    return this.serviceRepository.findAll();
  }

  @GetMapping("/{id}")
  public Service getService(@PathVariable UUID id) {
    return this.serviceRepository.findById(id)
        .orElseThrow(() -> ExceptionUtil.notFound("Service", id));
  }

  @PostMapping
  public ResponseEntity<Service> createService(@Valid @RequestBody Service service) {
    service.setServiceId(null); // the database ID is always generated here
    Service saved = this.serviceRepository.save(service);
    return ResponseEntity.created(URI.create("/services/" + saved.getServiceId())).body(saved);
  }

  @PutMapping("/{id}")
  public Service updateService(@PathVariable UUID id, @Valid @RequestBody Service service) {
    if (service.getServiceId() != null && !service.getServiceId().equals(id)) {
      throw ExceptionUtil.badRequest("The ID in the body does not match the ID in the URL");
    }
    getService(id); // 404 if it does not exist
    service.setServiceId(id);
    return this.serviceRepository.save(service);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void deleteService(@PathVariable UUID id) {
    this.serviceRepository.delete(getService(id));
  }
}
