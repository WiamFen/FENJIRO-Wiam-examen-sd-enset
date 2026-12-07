
package net.wiam.transferservice.commands.aggregates;

import lombok.extern.slf4j.Slf4j;
import net.wiam.transferservice.commands.commands.CreateTransferCommand;
import net.wiam.transferservice.commands.commands.UpdateTransferStatusCommand;
import net.wiam.transferservice.commands.commands.CancelTransferCommand;
import net.wiam.transferservice.events.TransferCreatedEvent;
import net.wiam.transferservice.events.TransferStatusUpdatedEvent;
import net.wiam.transferservice.events.TransferCanceledEvent;
import net.wiam.transferservice.enums.TransferType;
import net.wiam.transferservice.enums.TransferStatus;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.LocalDateTime;
import java.util.UUID;

@Aggregate
@Slf4j
public class TransferAggregate {

    @AggregateIdentifier
    private UUID id;

    private UUID beneficiaryId;
    private String ribDebiteur;
    private double montant;
    private String description;
    private LocalDateTime date;
    private TransferType type;
    private TransferStatus status;

    public TransferAggregate() {
    }

    // CREATE TRANSFER
    @CommandHandler
    public TransferAggregate(CreateTransferCommand command) {

        log.info("Handling CreateTransferCommand: {}", command.getId());

        if (command.getMontant() <= 100) {
            throw new IllegalArgumentException(
                    "Le montant doit être supérieur à 100 DH");
        }

        if (command.getBeneficiaryId() == null ||
                command.getRibDebiteur() == null ||
                command.getRibDebiteur().isBlank() ||
                command.getType() == null) {
            throw new IllegalArgumentException("Informations invalides");
        }

        if (!verifierSolde(command.getMontant())) {
            throw new IllegalArgumentException("Solde insuffisant");
        }

        AggregateLifecycle.apply(
                new TransferCreatedEvent(
                        command.getId(),
                        command.getBeneficiaryId(),
                        command.getRibDebiteur(),
                        command.getMontant(),
                        command.getDescription(),
                        command.getDate(),
                        command.getType(),
                        TransferStatus.PENDING
                )
        );
    }

    // UPDATE TRANSFER STATUS
    @CommandHandler
    public void handle(UpdateTransferStatusCommand command) {

        log.info("Handling UpdateTransferStatusCommand: {}", command.getId());

        if (status != TransferStatus.PENDING) {
            throw new IllegalStateException(
                    "Seul un virement PENDING peut changer de statut");
        }

        if (command.getStatus() != TransferStatus.EXECUTED &&
                command.getStatus() != TransferStatus.REJECTED) {
            throw new IllegalArgumentException("Transition de statut invalide");
        }

        AggregateLifecycle.apply(
                new TransferStatusUpdatedEvent(
                        id,
                        command.getStatus()
                )
        );
    }

    // CANCEL TRANSFER
    @CommandHandler
    public void handle(CancelTransferCommand command) {

        log.info("Handling CancelTransferCommand: {}", command.getId());

        if (status != TransferStatus.PENDING) {
            throw new IllegalStateException(
                    "Seul un virement PENDING peut être annulé");
        }

        AggregateLifecycle.apply(
                new TransferCanceledEvent(id)
        );
    }

    // EVENT SOURCING HANDLERS
    @EventSourcingHandler
    public void on(TransferCreatedEvent event) {

        log.info("Applying TransferCreatedEvent: {}", event.getId());

        this.id = event.getId();
        this.beneficiaryId = event.getBeneficiaryId();
        this.ribDebiteur = event.getRibDebiteur();
        this.montant = event.getMontant();
        this.description = event.getDescription();
        this.date = event.getDate();
        this.type = event.getType();
        this.status = event.getStatus();
    }

    @EventSourcingHandler
    public void on(TransferStatusUpdatedEvent event) {

        log.info("Applying TransferStatusUpdatedEvent: {}", event.getId());

        this.status = event.getStatus();
    }

    @EventSourcingHandler
    public void on(TransferCanceledEvent event) {

        log.info("Applying TransferCanceledEvent: {}", event.getId());

        this.status = TransferStatus.CANCELED;
    }

    // SIMULATED BALANCE CHECK
    private boolean verifierSolde(double montant) {
        double soldeDisponible = 10000;
        return montant <= soldeDisponible;
    }
}
