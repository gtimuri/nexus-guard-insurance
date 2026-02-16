package ru.itlab.ensuranceapp.core.repositories.entities;

import ru.itlab.ensuranceapp.core.domain.entities.AgreementEntity;
import ru.itlab.ensuranceapp.core.domain.entities.AgreementPersonEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AgreementPersonEntityRepository
        extends JpaRepository<AgreementPersonEntity, Long> {

    List<AgreementPersonEntity> findByAgreement(AgreementEntity agreement);

}
