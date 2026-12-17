package org.arones.application.port.out;

import org.arones.domain.model.TransferDom;

public interface RegisteredTransferEvtPublisherPort {

    public void sendEvent(TransferDom transferDom);
}
