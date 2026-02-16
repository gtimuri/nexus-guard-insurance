package ru.itlab.ensuranceapp.core.validations.person;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import ru.itlab.ensuranceapp.core.api.dto.AgreementDTO;
import ru.itlab.ensuranceapp.core.api.dto.PersonDTO;
import ru.itlab.ensuranceapp.core.api.dto.ValidationErrorDTO;
import ru.itlab.ensuranceapp.core.validations.ValidationErrorFactory;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor(access = AccessLevel.PACKAGE)
class EmptyPersonBirthDateValidation extends TravelPersonFieldValidationImpl {

    private final ValidationErrorFactory errorFactory;

    @Override
    public Optional<ValidationErrorDTO> validate(AgreementDTO agreement, PersonDTO person) {
        return (personBirthDateIsNull(person))
                ? Optional.of(errorFactory.buildError("ERROR_CODE_11"))
                : Optional.empty();
    }

    private boolean personBirthDateIsNull(PersonDTO person) {
        return person.getPersonBirthDate() == null;
    }

}
