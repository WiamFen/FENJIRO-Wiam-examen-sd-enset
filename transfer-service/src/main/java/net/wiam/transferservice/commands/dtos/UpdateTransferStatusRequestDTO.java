
package net.wiam.transferservice.commands.dtos;

import net.wiam.transferservice.enums.TransferStatus;

public record UpdateTransferStatusRequestDTO(
        TransferStatus status
) {}
