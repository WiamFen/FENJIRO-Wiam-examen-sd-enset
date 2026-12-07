
package net.wiam.transferservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.util.UUID;

@Getter
@AllArgsConstructor
public class CancelTransferCommand {

    @TargetAggregateIdentifier
    private UUID id;
}
