package org.arones.infrastructure.adapter.out.persistence.respository;

import java.util.Map;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.arones.infrastructure.adapter.out.persistence.entity.TransferNtt;


@ApplicationScoped
public class PanacheTransfersRepository implements PanacheRepository<TransferNtt> {

    public boolean existsByTrx(String trx) {
        return find("select 1 from TransferNtt where trx = :trx",
                            Map.of("trx", trx))
                .project(Integer.class)
                .firstResultOptional().isPresent();
    }
}
