
package net.wiam.transferservice.commands.dtos;

import net.wiam.transferservice.enums.TransferType;
import java.util.UUID;

public record CreateTransferRequestDTO(
        UUID beneficiaryId,
        String ribDebiteur,
        double montant,
        String description,
        TransferType type
) {}
