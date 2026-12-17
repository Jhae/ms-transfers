package org.arones.infrastructure.adapter.out.persistence.mapper;

import java.util.Objects;

import org.arones.domain.model.ComissionDom;
import org.arones.domain.model.TransferDom;
import org.arones.infrastructure.adapter.out.persistence.entity.ComisisionNtt;
import org.arones.infrastructure.adapter.out.persistence.entity.TransferNtt;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = MappingConstants.ComponentModel.JAKARTA)
public interface TransferNttMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(source = "originAccNumber",    target = "oriAccNumber")
    @Mapping(source = "originAccCurrency",  target = "oriCurrency")
    @Mapping(source = "totalDebited",       target = "oriTotalDebited")
    @Mapping(source = "destinyFullName",    target = "destFullName")
    @Mapping(source = "destinyAccount",     target = "destAccNumber")
    @Mapping(source = "destinyAccount",     target = "destCci")
    @Mapping(source = "destinyAccCurrency", target = "destCurrency")
    TransferNtt domainToNtt(TransferDom transferDom);

    @AfterMapping
    default void linkCommissions(@MappingTarget TransferNtt transferNtt) {
        if (Objects.nonNull(transferNtt.getCommissions())) {
            transferNtt.getCommissions().forEach(comisisionNtt -> {
                comisisionNtt.setTransfer(transferNtt);
            });
        }
    }

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "transferId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "transfer", ignore = true)
    ComisisionNtt comission(ComissionDom comissionDom);

}
