package web;

import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import data.repository.ServiceRepository;
import data.entity.Service;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("services")
@Slf4j

public class ServiceController {
  private final ServiceRepository serviceRepository;

  public ServiceController(ServiceRepository serviceRepository) {
    super();
    this.serviceRepository = serviceRepository;
  }

  @GetMapping
  public Iterable<Service> getAllServices(@RequestParam(required = false) String name) {
    if (StringUtils.hasLength(name)) {
      return this.serviceRepository.findByName(name).stream().toList();
    }
    return this.serviceRepository.findAll();
  }
}
