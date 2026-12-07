package net.wiam.beneficiaryservice.query.handlers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.wiam.beneficiaryservice.events.BeneficiaryCreatedEvent;
import net.wiam.beneficiaryservice.events.BeneficiaryUpdatedEvent;
import net.wiam.beneficiaryservice.events.BeneficiaryDeletedEvent;
import net.wiam.beneficiaryservice.query.entities.Beneficiary;
import net.wiam.beneficiaryservice.query.repositories.BeneficiaryRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class BeneficiaryEventHandler {

    private final BeneficiaryRepository repository;

    private QueryUpdateEmitter queryUpdateEmitter;

    public BeneficiaryEventHandler(BeneficiaryRepository repository, QueryUpdateEmitter queryUpdateEmitter) {
        this.repository = repository;
        this.queryUpdateEmitter = queryUpdateEmitter;
    }

    @EventHandler
    public void on(BeneficiaryCreatedEvent event) {
        log.info("Handling BeneficiaryCreatedEvent: {}", event.getId());

        Beneficiary beneficiary = Beneficiary.builder()
                .id(event.getId())
                .nom(event.getNom())
                .prenom(event.getPrenom())
                .rib(event.getRib())
                .typePersonne(event.getTypePersonne())
                .build();

        repository.save(beneficiary);
    }

    @EventHandler
    public void on(BeneficiaryUpdatedEvent event) {
        log.info("Handling BeneficiaryUpdatedEvent: {}", event.getId());

        Beneficiary beneficiary = repository.findById(event.getId())
                .orElseThrow(() -> new RuntimeException("Beneficiary not found"));

        beneficiary.setNom(event.getNom());
        beneficiary.setPrenom(event.getPrenom());
        beneficiary.setRib(event.getRib());
        beneficiary.setTypePersonne(event.getTypePersonne());

        repository.save(beneficiary);
    }

    @EventHandler
    public void on(BeneficiaryDeletedEvent event) {
        log.info("Handling BeneficiaryDeletedEvent: {}", event.getId());

        repository.deleteById(event.getId());
    }
}
