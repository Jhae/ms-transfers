package org.arones.application.port.out;

import org.arones.domain.model.TransferDom;

public interface TransfersRepositoryPort {
    Long save(TransferDom transferDom);
    boolean transferAlreadyProcessed(String trx);
}
