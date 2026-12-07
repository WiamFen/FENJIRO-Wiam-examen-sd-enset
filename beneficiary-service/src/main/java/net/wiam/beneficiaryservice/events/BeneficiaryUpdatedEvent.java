package net.wiam.beneficiaryservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.wiam.beneficiaryservice.enums.TypePersonne;

import java.util.UUID;

@Getter @AllArgsConstructor
public class BeneficiaryUpdatedEvent {
    private UUID id;
    private String nom;
    private String prenom;
    private String rib;
    private TypePersonne typePersonne;
}
