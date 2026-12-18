package sn.ept.dic2.boutique.operation;

import jakarta.persistence.*;
import jakarta.validation.constraints.PositiveOrZero;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import sn.ept.dic2.boutique.commun.EntiteBase;
import sn.ept.dic2.boutique.commun.Schemas;

import java.math.BigDecimal;
import java.time.Instant;

// on peut payer une opération en plusieurs fois
@Entity
@Table(name = "paiement", catalog = Schemas.OPERATION)
public class Paiement extends EntiteBase {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "operation_id", nullable = false)
    private Operation operation;

    @PositiveOrZero
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal montant;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false, length = 20)
    private ModePaiement mode;

    @Column(nullable = false)
    private Instant datePaiement;

    protected Paiement() {
    }

    Paiement(Operation operation, BigDecimal montant, ModePaiement mode) {
        this.operation = operation;
        this.montant = montant;
        this.mode = mode;
        this.datePaiement = Instant.now();
    }

    public Operation getOperation() {
        return operation;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public ModePaiement getMode() {
        return mode;
    }

    public Instant getDatePaiement() {
        return datePaiement;
    }
}
