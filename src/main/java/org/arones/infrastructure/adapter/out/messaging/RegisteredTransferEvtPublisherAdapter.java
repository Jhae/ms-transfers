package org.arones.infrastructure.adapter.out.messaging;

import io.smallrye.reactive.messaging.kafka.api.OutgoingKafkaRecordMetadata;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import org.arones.application.port.out.RegisteredTransferEvtPublisherPort;
import org.arones.domain.model.TransferDom;
import org.arones.infrastructure.adapter.mapper.TransferEventMapper;
import org.arones.transfers.events.Status;
import org.arones.transfers.events.TransferEvent;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.eclipse.microprofile.reactive.messaging.Message;

@ApplicationScoped
@Slf4j
public class RegisteredTransferEvtPublisherAdapter
        implements RegisteredTransferEvtPublisherPort {

    private final Emitter<TransferEvent> registeredTransferEventEmitter;
    private final TransferEventMapper transferEventMapper;

    @Inject
    public RegisteredTransferEvtPublisherAdapter(
            @Channel("registered-transfer-event-out")
            Emitter<TransferEvent> registeredTransferEventEmitter,
            TransferEventMapper transferEventMapper
    ) {
        this.registeredTransferEventEmitter = registeredTransferEventEmitter;
        this.transferEventMapper = transferEventMapper;
    }

    @Override
    public void sendEvent(TransferDom transferDom) {
        final TransferEvent transferEvent =
                transferEventMapper.domainToEvent(transferDom, Status.COMPLETED);
        final OutgoingKafkaRecordMetadata<String> key =
                OutgoingKafkaRecordMetadata.<String>builder()
                .withKey(transferDom.trx().toString())
                .build();
        final Message<TransferEvent> message = Message.of(transferEvent).addMetadata(key);
        log.debug("evento a enviar - key: {}", key);
        log.debug("evento a enviar - evento: {}", transferEvent);
        registeredTransferEventEmitter.send(message);
        log.debug("evento enviado");
    }

    public void sendFailedEvent(TransferEvent transferEvent) {
        transferEvent.setStatus(Status.FAILED);
        final OutgoingKafkaRecordMetadata<String> key =
                OutgoingKafkaRecordMetadata.<String>builder()
                        .withKey(transferEvent.getTrx().toString())
                        .build();
        final Message<TransferEvent> message = Message.of(transferEvent).addMetadata(key);
        log.debug("evento a enviar - key: {}", key);
        log.debug("evento a enviar - evento: {}", transferEvent);
        registeredTransferEventEmitter.send(message);
        log.debug("evento enviado");
    }
}
