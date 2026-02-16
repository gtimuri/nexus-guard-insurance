package ru.itlab.ensuranceapp.core.validations.person;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import ru.itlab.ensuranceapp.core.api.dto.AgreementDTO;
import ru.itlab.ensuranceapp.core.api.dto.PersonDTO;
import ru.itlab.ensuranceapp.core.api.dto.ValidationErrorDTO;
import ru.itlab.ensuranceapp.core.util.DateTimeUtil;
import ru.itlab.ensuranceapp.core.validations.ValidationErrorFactory;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.Optional;

@Component
@RequiredArgsConstructor(access = AccessLevel.PACKAGE)
class PersonBirthDateInThePastValidation extends TravelPersonFieldValidationImpl {

    private final DateTimeUtil dateTimeUtil;
    private final ValidationErrorFactory errorFactory;

    @Override
    public Optional<ValidationErrorDTO> validate(AgreementDTO agreement, PersonDTO person) {
        Date personBirthDate = person.getPersonBirthDate();
        Date currentDateTime = dateTimeUtil.getCurrentDateTime();
        return (personBirthDate != null && personBirthDate.after(currentDateTime))
                ? Optional.of(errorFactory.buildError("ERROR_CODE_12"))
                : Optional.empty();
    }

}
