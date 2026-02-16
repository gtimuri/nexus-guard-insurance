package ru.itlab.ensuranceapp.core.validations;

import ru.itlab.ensuranceapp.core.api.dto.ValidationErrorDTO;

import java.util.List;

public interface TravelAgreementUuidValidator {

    List<ValidationErrorDTO> validate(String uuid);

}
