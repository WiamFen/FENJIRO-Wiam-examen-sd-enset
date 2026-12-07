
package net.wiam.transferservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.wiam.transferservice.enums.TransferType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class CreateTransferCommand {

    @TargetAggregateIdentifier
    private UUID id;

    private UUID beneficiaryId;
    private String ribDebiteur;
    private double montant;
    private String description;
    private LocalDateTime date;
    private TransferType type;
}
