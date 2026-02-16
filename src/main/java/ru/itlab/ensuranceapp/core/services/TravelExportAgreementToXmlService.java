package ru.itlab.ensuranceapp.core.services;

import ru.itlab.ensuranceapp.core.api.command.TravelExportAgreementToXmlCoreCommand;
import ru.itlab.ensuranceapp.core.api.command.TravelExportAgreementToXmlCoreResult;

public interface TravelExportAgreementToXmlService {

    TravelExportAgreementToXmlCoreResult export(TravelExportAgreementToXmlCoreCommand command);

}
