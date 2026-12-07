
package net.wiam.transferservice.commands.controllers;

import lombok.RequiredArgsConstructor;
import net.wiam.transferservice.commands.commands.CreateTransferCommand;
import net.wiam.transferservice.commands.commands.UpdateTransferStatusCommand;
import net.wiam.transferservice.commands.commands.CancelTransferCommand;
import net.wiam.transferservice.commands.dtos.CreateTransferRequestDTO;
import net.wiam.transferservice.commands.dtos.UpdateTransferStatusRequestDTO;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/transfers")
public class TransferCommandController {

    private final CommandGateway commandGateway;

    public TransferCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping("/add")
    public CompletableFuture<String> createTransfer(
            @RequestBody CreateTransferRequestDTO request) {

        UUID id = UUID.randomUUID();

        return commandGateway.send(
                new CreateTransferCommand(
                        id,
                        request.beneficiaryId(),
                        request.ribDebiteur(),
                        request.montant(),
                        request.description(),
                        LocalDateTime.now(),
                        request.type()
                )
        ).thenApply(result -> "Transfer created successfully. ID: " + id);
    }

    @PutMapping("/status/{id}")
    public CompletableFuture<String> updateTransferStatus(
            @PathVariable UUID id,
            @RequestBody UpdateTransferStatusRequestDTO request) {

        return commandGateway.send(
                new UpdateTransferStatusCommand(
                        id,
                        request.status()
                )
        ).thenApply(result -> "Transfer status updated successfully");
    }

    @DeleteMapping("/cancel/{id}")
    public CompletableFuture<String> cancelTransfer(
            @PathVariable UUID id) {

        return commandGateway.send(
                new CancelTransferCommand(id)
        ).thenApply(result -> "Transfer canceled successfully");
    }
}
