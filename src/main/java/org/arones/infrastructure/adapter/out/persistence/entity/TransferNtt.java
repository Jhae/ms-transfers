package org.arones.infrastructure.adapter.out.persistence.entity;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;


@NoArgsConstructor @Getter @Setter
@ToString
@Entity
@Table(name = "transfers")
public class TransferNtt {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long           id;
    private String         trx;
    private Long           cliId;
    private String         type;
    private String         cliFullName;
    private String         oriAccNumber;
    private String         oriCurrency;
    private BigDecimal     oriTotalDebited;
    private BigDecimal     amount;
    private String         requestedCurrency;
    private String         destFullName;
    private String         destAccNumber;
    private String         destCci;
    private String         destCurrency;
    @CreationTimestamp
    private OffsetDateTime createdAt;

    @ToString.Exclude
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "transfer", cascade = CascadeType.PERSIST)
    List<ComisisionNtt>    commissions;
}
