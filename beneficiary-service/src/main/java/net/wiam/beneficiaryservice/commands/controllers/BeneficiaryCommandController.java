package net.wiam.beneficiaryservice.commands.controllers;

import net.wiam.beneficiaryservice.commands.commands.*;
import net.wiam.beneficiaryservice.commands.dtos.*;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/beneficiaries")
public class BeneficiaryCommandController {
    private CommandGateway commandGateway;
    private EventStore eventStore;

    public BeneficiaryCommandController(CommandGateway commandGateway,EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/add")
    public CompletableFuture<String> addBeneficiary(
            @RequestBody CreateBeneficiaryRequestDTO request) {

        UUID id = UUID.randomUUID();

        return commandGateway.send(new CreateBeneficiaryCommand(
                id,
                request.nom(),
                request.prenom(),
                request.rib(),
                request.typePersonne()
        )).thenApply(result ->
                "Beneficiary created successfully with id: " + id);
    }

    @PutMapping("/update/{id}")
    public CompletableFuture<String> updateBeneficiary(
            @PathVariable UUID id,
            @RequestBody UpdateBeneficiaryRequestDTO request) {

        return commandGateway.send(new UpdateBeneficiaryCommand(
                id,
                request.nom(),
                request.prenom(),
                request.rib(),
                request.typePersonne()
        )).thenApply(result -> "Beneficiary updated successfully");
    }

    @DeleteMapping("/delete/{id}")
    public CompletableFuture<String> deleteBeneficiary(
            @PathVariable UUID id) {

        return commandGateway.send(new DeleteBeneficiaryCommand(
                id
        )).thenApply(result -> "Beneficiary deleted successfully");
    }

    @ExceptionHandler(Exception.class)
    public String exceptionHandler(Exception e) {
        return e.getMessage();
    }

    @GetMapping("/events/{id}")
    public Stream<?> eventStore(@PathVariable UUID id) {
        return eventStore.readEvents(id.toString()).asStream();
    }
}
