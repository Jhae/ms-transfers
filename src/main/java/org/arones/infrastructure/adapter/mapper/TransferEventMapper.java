package org.arones.infrastructure.adapter.mapper;

import java.time.OffsetDateTime;

import org.arones.domain.model.TransferDom;
import org.arones.transfers.events.Status;
import org.arones.transfers.events.TransferEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;


@Mapper(componentModel = MappingConstants.ComponentModel.JAKARTA)
public interface TransferEventMapper {

    TransferEvent domainToEvent(TransferDom transferDom);
    @Mapping(source = "status", target = "status")
    TransferEvent domainToEvent(TransferDom transferDom, Status status);
    default String createdAt(OffsetDateTime createdAt) {
        return createdAt == null ? null : createdAt.toString();
    }

    TransferDom eventToDomain(TransferEvent transferEvent);
    default OffsetDateTime createdAt(String createdAt) {
        return createdAt == null ? null : OffsetDateTime.parse(createdAt);
    }

}
