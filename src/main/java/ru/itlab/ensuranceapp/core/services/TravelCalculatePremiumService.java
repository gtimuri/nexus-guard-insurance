package ru.itlab.ensuranceapp.core.services;

import ru.itlab.ensuranceapp.core.api.command.TravelCalculatePremiumCoreCommand;
import ru.itlab.ensuranceapp.core.api.command.TravelCalculatePremiumCoreResult;

public interface TravelCalculatePremiumService {

    TravelCalculatePremiumCoreResult calculatePremium(TravelCalculatePremiumCoreCommand command);

}
