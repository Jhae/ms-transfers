package org.arones.application.usecase;

import java.math.BigDecimal;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.arones.application.port.out.RegisteredTransferEvtPublisherPort;
import org.arones.application.port.out.TransfersRepositoryPort;
import org.arones.domain.exception.TransferAlreadyProcessed;
import org.arones.domain.model.TransferDom;


@ApplicationScoped
@Slf4j
public class RegisterTransferUseCase {

    private final TransfersRepositoryPort transfersRepositoryPort;
    private final RegisteredTransferEvtPublisherPort registeredTransferEvtPublisherPort;

    public RegisterTransferUseCase(
            TransfersRepositoryPort transfersRepositoryPort,
            RegisteredTransferEvtPublisherPort registeredTransferEvtPublisherPort
    ) {
        this.transfersRepositoryPort = transfersRepositoryPort;
        this.registeredTransferEvtPublisherPort = registeredTransferEvtPublisherPort;
    }

    @Transactional
    public void registerTransfer(TransferDom transferDom) {
        log.info("incio registro de transfrencia UC - transferDom: {}", transferDom);

        log.debug("se validara si trx de transf ya fue precesada anter: {}", transferDom.trx());
        final boolean trxAlreadyProcessed =
                transfersRepositoryPort.transferAlreadyProcessed(transferDom.trx().toString());
        log.debug("resultado validacion: {}", trxAlreadyProcessed);

        if (trxAlreadyProcessed) {
            throw new TransferAlreadyProcessed("La transferencia %s ya fue procesada anterioremnte."
                    .formatted(transferDom.trx().toString()));
        }

        log.debug("se guardarara la transferencia : {}", transferDom.trx());
        final Long trfId = transfersRepositoryPort.save(transferDom);
        log.debug("se guardo la transferencia con id: {}", trfId);

        // VBalidacion de Rollback
        if (transferDom.amount().compareTo(new BigDecimal("100.00")) > 0) {
            throw new RuntimeException("TEST de ROLLLNBACK");
        }

        log.debug("manda a publicar evento registered-transfer-event");
        registeredTransferEvtPublisherPort.sendEvent(transferDom);
        log.debug("fin registro de transfrencia UC");


    }

}
