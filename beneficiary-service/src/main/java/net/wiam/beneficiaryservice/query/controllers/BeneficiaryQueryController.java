package net.wiam.beneficiaryservice.query.controllers;

import lombok.RequiredArgsConstructor;
import net.wiam.beneficiaryservice.query.dtos.BeneficiaryResponseDTO;
import net.wiam.beneficiaryservice.query.queries.GetBeneficiaryByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/beneficiaries")
public class BeneficiaryQueryController {

    private final QueryGateway queryGateway;

    public BeneficiaryQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/{id}")
    public CompletableFuture<BeneficiaryResponseDTO> getBeneficiaryById(
            @PathVariable UUID id) {

        return queryGateway.query(
                new GetBeneficiaryByIdQuery(id),
                ResponseTypes.instanceOf(BeneficiaryResponseDTO.class)
        );
    }
}
