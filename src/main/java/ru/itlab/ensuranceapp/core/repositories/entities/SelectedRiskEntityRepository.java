package ru.itlab.ensuranceapp.core.repositories.entities;

import ru.itlab.ensuranceapp.core.domain.entities.AgreementEntity;
import ru.itlab.ensuranceapp.core.domain.entities.SelectedRiskEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SelectedRiskEntityRepository extends JpaRepository<SelectedRiskEntity, Long> {

    List<SelectedRiskEntity> findByAgreement(AgreementEntity agreement);

}
