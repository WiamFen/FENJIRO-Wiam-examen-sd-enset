package net.wiam.transferservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.wiam.transferservice.enums.TransferStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.util.UUID;

@Getter
@AllArgsConstructor
public class UpdateTransferStatusCommand {
    @TargetAggregateIdentifier
    private UUID id;
    private TransferStatus status;
}
