package narendercheema.com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = { "narendercheema.com", "web" })
@org.springframework.boot.autoconfigure.domain.EntityScan("data.entity")
@org.springframework.data.jpa.repository.config.EnableJpaRepositories("data.repository")
public class WisdomApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(WisdomApiApplication.class, args);
    }
}