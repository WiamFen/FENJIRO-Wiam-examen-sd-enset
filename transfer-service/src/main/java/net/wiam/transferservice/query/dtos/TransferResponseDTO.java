
package net.wiam.transferservice.query.dtos;

import net.wiam.transferservice.enums.TransferType;
import net.wiam.transferservice.enums.TransferStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record TransferResponseDTO(
        UUID id,
        UUID beneficiaryId,
        String ribDebiteur,
        double montant,
        String description,
        LocalDateTime date,
        TransferType type,
        TransferStatus status
) {}
