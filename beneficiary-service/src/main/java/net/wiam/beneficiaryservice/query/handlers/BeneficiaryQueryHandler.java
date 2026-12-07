package net.wiam.beneficiaryservice.query.handlers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.wiam.beneficiaryservice.query.dtos.BeneficiaryResponseDTO;
import net.wiam.beneficiaryservice.query.entities.Beneficiary;
import net.wiam.beneficiaryservice.query.queries.GetBeneficiaryByIdQuery;
import net.wiam.beneficiaryservice.query.repositories.BeneficiaryRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class BeneficiaryQueryHandler {

    private final BeneficiaryRepository repository;

    public BeneficiaryQueryHandler(BeneficiaryRepository repository) {
        this.repository = repository;
    }

    @QueryHandler
    public BeneficiaryResponseDTO handle(GetBeneficiaryByIdQuery query) {
        log.info("Handling GetBeneficiaryByIdQuery: {}", query.getId());

        Beneficiary beneficiary = repository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Beneficiary not found"));

        return new BeneficiaryResponseDTO(
                beneficiary.getId(),
                beneficiary.getNom(),
                beneficiary.getPrenom(),
                beneficiary.getRib(),
                beneficiary.getTypePersonne()
        );
    }
}
