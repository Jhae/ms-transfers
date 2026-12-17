package org.arones.infrastructure.adapter.out.persistence.respository;

import io.quarkus.runtime.Startup;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import lombok.extern.slf4j.Slf4j;

@ApplicationScoped
@Startup
@Slf4j
public class Test {
    @Inject
    PanacheTransfersRepository panacheTransfersRepository;


    @PostConstruct
    void init() {
      log.info("iniiiiiiiiiiiiittttttt: {}", panacheTransfersRepository.listAll());
    }
}
