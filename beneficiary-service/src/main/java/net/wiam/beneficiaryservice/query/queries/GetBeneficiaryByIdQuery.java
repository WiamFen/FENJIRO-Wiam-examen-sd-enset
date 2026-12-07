package net.wiam.beneficiaryservice.query.queries;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter @AllArgsConstructor
public class GetBeneficiaryByIdQuery {
    private UUID id;
}
