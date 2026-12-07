package net.wiam.beneficiaryservice.query.dtos;

import net.wiam.beneficiaryservice.enums.TypePersonne;

import java.util.UUID;

public record BeneficiaryResponseDTO(UUID id, String nom, String prenom, String rib, TypePersonne typePersonne) {
}
