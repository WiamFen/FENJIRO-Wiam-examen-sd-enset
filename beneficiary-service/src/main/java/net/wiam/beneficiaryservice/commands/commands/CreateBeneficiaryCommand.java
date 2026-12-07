package net.wiam.beneficiaryservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.wiam.beneficiaryservice.enums.TypePersonne;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.util.UUID;

@Getter @AllArgsConstructor
public class CreateBeneficiaryCommand {
    @TargetAggregateIdentifier
    private UUID id;
    private String nom;
    private String prenom;
    private String rib;
    private TypePersonne typePersonne;
}
