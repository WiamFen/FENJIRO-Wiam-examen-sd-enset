package net.wiam.beneficiaryservice.commands.dtos;

import net.wiam.beneficiaryservice.enums.TypePersonne;

public record CreateBeneficiaryRequestDTO(String nom, String prenom, String rib, TypePersonne typePersonne) {
}
