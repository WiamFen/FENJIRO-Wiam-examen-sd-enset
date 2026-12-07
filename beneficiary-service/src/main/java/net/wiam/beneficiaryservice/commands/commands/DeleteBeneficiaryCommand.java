package net.wiam.beneficiaryservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.util.UUID;

@Getter @AllArgsConstructor
public class DeleteBeneficiaryCommand {
    @TargetAggregateIdentifier
    private UUID id;
}
