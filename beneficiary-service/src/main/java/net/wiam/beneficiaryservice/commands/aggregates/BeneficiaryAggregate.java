package net.wiam.beneficiaryservice.commands.aggregates;

import lombok.extern.slf4j.Slf4j;
import net.wiam.beneficiaryservice.commands.commands.*;
import net.wiam.beneficiaryservice.events.*;
import net.wiam.beneficiaryservice.enums.TypePersonne;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.util.UUID;

@Aggregate
@Slf4j
public class BeneficiaryAggregate {

    @AggregateIdentifier
    private UUID id;
    private String nom;
    private String prenom;
    private String rib;
    private TypePersonne typePersonne;
    private boolean deleted;

    // Pour Axon
    public BeneficiaryAggregate() {}

    // CREATE
    @CommandHandler
    public BeneficiaryAggregate(CreateBeneficiaryCommand command) {

        log.info("##### CreateBeneficiaryCommand Received #####");

        if (command.getNom() == null || command.getNom().isBlank())
            throw new IllegalArgumentException("Name is required");

        if (command.getRib() == null || command.getRib().isBlank())
            throw new IllegalArgumentException("RIB is required");

        if (!verifierRib(command.getRib()))
            throw new IllegalArgumentException("Invalid RIB");

        if (command.getTypePersonne() == null)
            throw new IllegalArgumentException("Person type is required");

        AggregateLifecycle.apply(new BeneficiaryCreatedEvent(
                command.getId(),
                command.getNom(),
                command.getPrenom(),
                command.getRib(),
                command.getTypePersonne()
        ));
    }

    // UPDATE
    @CommandHandler
    public void handle(UpdateBeneficiaryCommand command) {

        log.info("##### UpdateBeneficiaryCommand Received #####");

        if (deleted)
            throw new IllegalArgumentException("Beneficiary is deleted");

        if (command.getNom() == null || command.getNom().isBlank())
            throw new IllegalArgumentException("Name is required");

        if (command.getRib() == null || !verifierRib(command.getRib()))
            throw new IllegalArgumentException("Invalid RIB");

        if (command.getTypePersonne() == null)
            throw new IllegalArgumentException("Person type is required");

        AggregateLifecycle.apply(new BeneficiaryUpdatedEvent(
                command.getId(),
                command.getNom(),
                command.getPrenom(),
                command.getRib(),
                command.getTypePersonne()
        ));
    }

    // DELETE
    @CommandHandler
    public void handle(DeleteBeneficiaryCommand command) {

        log.info("##### DeleteBeneficiaryCommand Received #####");

        if (deleted)
            throw new IllegalArgumentException("Beneficiary already deleted");

        AggregateLifecycle.apply(new BeneficiaryDeletedEvent(
                command.getId()
        ));
    }

    // EVENT SOURCING HANDLERS

    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {

        log.info("##### BeneficiaryCreatedEvent Occurred #####");

        this.id = event.getId();
        this.nom = event.getNom();
        this.prenom = event.getPrenom();
        this.rib = event.getRib();
        this.typePersonne = event.getTypePersonne();
        this.deleted = false;
    }

    @EventSourcingHandler
    public void on(BeneficiaryUpdatedEvent event) {

        log.info("##### BeneficiaryUpdatedEvent Occurred #####");

        this.id = event.getId();
        this.nom = event.getNom();
        this.prenom = event.getPrenom();
        this.rib = event.getRib();
        this.typePersonne = event.getTypePersonne();
    }

    @EventSourcingHandler
    public void on(BeneficiaryDeletedEvent event) {

        log.info("##### BeneficiaryDeletedEvent Occurred #####");

        this.deleted = true;
    }

    // Simulation de la validation du service REST de vérification du RIB
    private boolean verifierRib(String rib) {

        log.info("##### Simulating RIB validation #####");

        return rib != null && rib.matches("\\d{24}");
    }
}
