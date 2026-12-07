
package net.wiam.transferservice.query.handlers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.wiam.transferservice.events.TransferCreatedEvent;
import net.wiam.transferservice.events.TransferStatusUpdatedEvent;
import net.wiam.transferservice.events.TransferCanceledEvent;
import net.wiam.transferservice.query.entities.Transfer;
import net.wiam.transferservice.query.repositories.TransferRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class TransferEventHandler {

    private final TransferRepository repository;

    public TransferEventHandler(TransferRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(TransferCreatedEvent event) {

        log.info("Handling TransferCreatedEvent: {}", event.getId());

        Transfer transfer = Transfer.builder()
                .id(event.getId())
                .beneficiaryId(event.getBeneficiaryId())
                .ribDebiteur(event.getRibDebiteur())
                .montant(event.getMontant())
                .description(event.getDescription())
                .date(event.getDate())
                .type(event.getType())
                .status(event.getStatus())
                .build();

        repository.save(transfer);
    }

    @EventHandler
    public void on(TransferStatusUpdatedEvent event) {

        log.info("Handling TransferStatusUpdatedEvent: {}", event.getId());

        Transfer transfer = repository.findById(event.getId())
                .orElseThrow(() -> new RuntimeException("Transfer not found"));

        transfer.setStatus(event.getStatus());

        repository.save(transfer);
    }

    @EventHandler
    public void on(TransferCanceledEvent event) {

        log.info("Handling TransferCanceledEvent: {}", event.getId());

        Transfer transfer = repository.findById(event.getId())
                .orElseThrow(() -> new RuntimeException("Transfer not found"));

        transfer.setStatus(
                net.wiam.transferservice.enums.TransferStatus.CANCELED
        );

        repository.save(transfer);
    }
}
