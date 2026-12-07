
package net.wiam.transferservice.query.handlers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.wiam.transferservice.query.dtos.TransferResponseDTO;
import net.wiam.transferservice.query.entities.Transfer;
import net.wiam.transferservice.query.queries.GetTransferByIdQuery;
import net.wiam.transferservice.query.queries.GetAllTransfersQuery;
import net.wiam.transferservice.query.repositories.TransferRepository;

import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
public class TransferQueryHandler {

    private final TransferRepository repository;

    @QueryHandler
    public TransferResponseDTO handle(GetTransferByIdQuery query) {

        log.info("Handling GetTransferByIdQuery: {}", query.getId());

        Transfer transfer = repository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Transfer not found"));

        return toDTO(transfer);
    }

    @QueryHandler
    public List<TransferResponseDTO> handle(GetAllTransfersQuery query) {

        log.info("Handling GetAllTransfersQuery");

        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    private TransferResponseDTO toDTO(Transfer transfer) {

        return new TransferResponseDTO(
                transfer.getId(),
                transfer.getBeneficiaryId(),
                transfer.getRibDebiteur(),
                transfer.getMontant(),
                transfer.getDescription(),
                transfer.getDate(),
                transfer.getType(),
                transfer.getStatus()
        );
    }
}
