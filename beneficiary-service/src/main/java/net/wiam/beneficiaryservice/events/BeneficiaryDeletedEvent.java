package net.wiam.beneficiaryservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter @AllArgsConstructor
public class BeneficiaryDeletedEvent {
    private UUID id;
}
