
package net.wiam.transferservice.query.controllers;

import lombok.RequiredArgsConstructor;
import net.wiam.transferservice.query.dtos.TransferResponseDTO;
import net.wiam.transferservice.query.queries.GetTransferByIdQuery;
import net.wiam.transferservice.query.queries.GetAllTransfersQuery;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/transfers")
@RequiredArgsConstructor
public class TransferQueryController {

    private final QueryGateway queryGateway;

    @GetMapping("/{id}")
    public CompletableFuture<TransferResponseDTO> getTransferById(
            @PathVariable UUID id) {

        return queryGateway.query(
                new GetTransferByIdQuery(id),
                ResponseTypes.instanceOf(TransferResponseDTO.class)
        );
    }

    @GetMapping("/all")
    public CompletableFuture<List<TransferResponseDTO>> getAllTransfers() {

        return queryGateway.query(
                new GetAllTransfersQuery(),
                ResponseTypes.multipleInstancesOf(TransferResponseDTO.class)
        );
    }
}
