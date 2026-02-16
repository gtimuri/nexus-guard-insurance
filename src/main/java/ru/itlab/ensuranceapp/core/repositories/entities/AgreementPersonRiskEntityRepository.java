package ru.itlab.ensuranceapp.core.repositories.entities;

import ru.itlab.ensuranceapp.core.domain.entities.AgreementPersonEntity;
import ru.itlab.ensuranceapp.core.domain.entities.AgreementPersonRiskEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AgreementPersonRiskEntityRepository
        extends JpaRepository<AgreementPersonRiskEntity, Long> {

    List<AgreementPersonRiskEntity> findByAgreementPerson(AgreementPersonEntity agreementPerson);

}
