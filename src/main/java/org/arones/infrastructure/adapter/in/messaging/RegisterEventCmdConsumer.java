package org.arones.infrastructure.adapter.in.messaging;

import jakarta.enterprise.context.ApplicationScoped;
import lombok.extern.slf4j.Slf4j;
import org.arones.application.usecase.RegisterTransferUseCase;
import org.arones.domain.model.TransferDom;
import org.arones.infrastructure.adapter.mapper.TransferEventMapper;
import org.arones.infrastructure.adapter.out.messaging.RegisteredTransferEvtPublisherAdapter;
import org.arones.transfers.events.TransferEvent;
import org.eclipse.microprofile.reactive.messaging.Incoming;

@ApplicationScoped
@Slf4j
public class RegisterEventCmdConsumer {

    private final RegisterTransferUseCase registerTransferUseCase;
    private final TransferEventMapper transferEventMapper;
    private final RegisteredTransferEvtPublisherAdapter registeredTransferEvtPublisherAdapter;

    public RegisterEventCmdConsumer(
            RegisterTransferUseCase registerTransferUseCase,
            TransferEventMapper transferEventMapper,
            RegisteredTransferEvtPublisherAdapter registeredTransferEvtPublisherAdapter
    ) {
        this.registerTransferUseCase = registerTransferUseCase;
        this.transferEventMapper = transferEventMapper;
        this.registeredTransferEvtPublisherAdapter = registeredTransferEvtPublisherAdapter;
    }

    @Incoming("register-transfer-cmd-in")
    public void handle(TransferEvent transferEvent) {
        try {
            log.info("inicio de consumo evento register-transfer-cmd");
            final TransferDom transferDom = transferEventMapper.eventToDomain(transferEvent);
            registerTransferUseCase.registerTransfer(transferDom);
        } catch (Exception exception) {
            log.error("Error en calculo de comisiones", exception);
            registeredTransferEvtPublisherAdapter.sendFailedEvent(transferEvent);
        }
    }
}
