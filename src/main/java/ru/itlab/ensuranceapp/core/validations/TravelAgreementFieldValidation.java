package ru.itlab.ensuranceapp.core.validations;

import ru.itlab.ensuranceapp.core.api.dto.AgreementDTO;
import ru.itlab.ensuranceapp.core.api.dto.ValidationErrorDTO;

import java.util.List;
import java.util.Optional;

public interface TravelAgreementFieldValidation {

    Optional<ValidationErrorDTO> validate(AgreementDTO agreement);

    List<ValidationErrorDTO> validateList(AgreementDTO agreement);

}
