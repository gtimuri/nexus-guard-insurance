package ru.itlab.ensuranceapp.core.services;

import ru.itlab.ensuranceapp.core.api.command.TravelGetNotExportedAgreementUuidsCoreCommand;
import ru.itlab.ensuranceapp.core.api.command.TravelGetNotExportedAgreementUuidsCoreResult;

public interface TravelGetNotExportedAgreementUuidsService {

    TravelGetNotExportedAgreementUuidsCoreResult getAgreementUuids(TravelGetNotExportedAgreementUuidsCoreCommand command);

}
