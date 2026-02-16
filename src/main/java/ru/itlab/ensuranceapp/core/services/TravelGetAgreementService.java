package ru.itlab.ensuranceapp.core.services;

import ru.itlab.ensuranceapp.core.api.command.TravelGetAgreementCoreCommand;
import ru.itlab.ensuranceapp.core.api.command.TravelGetAgreementCoreResult;

public interface TravelGetAgreementService {

    TravelGetAgreementCoreResult getAgreement(TravelGetAgreementCoreCommand command);

}
