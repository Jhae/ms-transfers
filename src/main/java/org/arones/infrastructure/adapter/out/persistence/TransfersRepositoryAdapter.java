package org.arones.infrastructure.adapter.out.persistence;

import jakarta.enterprise.context.ApplicationScoped;
import lombok.extern.slf4j.Slf4j;
import org.arones.application.port.out.TransfersRepositoryPort;
import org.arones.domain.model.TransferDom;
import org.arones.infrastructure.adapter.out.persistence.entity.TransferNtt;
import org.arones.infrastructure.adapter.out.persistence.mapper.TransferNttMapper;
import org.arones.infrastructure.adapter.out.persistence.respository.PanacheTransfersRepository;

@ApplicationScoped
@Slf4j
public class TransfersRepositoryAdapter implements TransfersRepositoryPort {
    private final PanacheTransfersRepository panacheTransfersRepository;
    private final TransferNttMapper transferNttMapper;

    public TransfersRepositoryAdapter(
            PanacheTransfersRepository panacheTransfersRepository,
            TransferNttMapper transferNttMapper
    ) {
        this.panacheTransfersRepository = panacheTransfersRepository;
        this.transferNttMapper = transferNttMapper;
    }

    @Override
    public Long save(TransferDom transferDom) {
        final TransferNtt transferNtt = transferNttMapper.domainToNtt(transferDom);
        panacheTransfersRepository.persist(transferNtt);
        return transferNtt.getId();
    }

    @Override
    public boolean transferAlreadyProcessed(String trx) {
        return panacheTransfersRepository.existsByTrx(trx);
    }
}
