
package net.wiam.transferservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.wiam.transferservice.enums.TransferType;
import net.wiam.transferservice.enums.TransferStatus;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class TransferCreatedEvent {

    private UUID id;
    private UUID beneficiaryId;
    private String ribDebiteur;
    private double montant;
    private String description;
    private LocalDateTime date;
    private TransferType type;
    private TransferStatus status;
}
