package ru.itlab.ensuranceapp.rest.internal;

import com.google.common.base.Stopwatch;
import ru.itlab.ensuranceapp.core.api.command.TravelGetAgreementCoreCommand;
import ru.itlab.ensuranceapp.core.api.command.TravelGetAgreementCoreResult;
import ru.itlab.ensuranceapp.core.services.TravelGetAgreementService;
import ru.itlab.ensuranceapp.dto.internal.GetAgreementDtoConverter;
import ru.itlab.ensuranceapp.dto.internal.TravelGetAgreementResponse;
import ru.itlab.ensuranceapp.rest.common.TravelRestRequestExecutionTimeLogger;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/insurance/travel/api/internal/agreement")
public class TravelGetAgreementRestController {

	private final TravelGetAgreementRequestLogger requestLogger;
	private final TravelGetAgreementResponseLogger responseLogger;
	private final TravelRestRequestExecutionTimeLogger executionTimeLogger;
	private final TravelGetAgreementService getAgreementService;
	private final GetAgreementDtoConverter dtoConverter;

	TravelGetAgreementRestController(TravelGetAgreementRequestLogger requestLogger, 
									 TravelGetAgreementResponseLogger responseLogger, 
									 TravelRestRequestExecutionTimeLogger executionTimeLogger, 
									 TravelGetAgreementService getAgreementService, 
									 GetAgreementDtoConverter dtoConverter) {
		this.requestLogger = requestLogger;
		this.responseLogger = responseLogger;
		this.executionTimeLogger = executionTimeLogger;
		this.getAgreementService = getAgreementService;
		this.dtoConverter = dtoConverter;
	}

	@GetMapping(path = "/{uuid}",
			produces = "application/json")
	public TravelGetAgreementResponse getAgreement(@PathVariable("uuid") String uuid) {
		Stopwatch stopwatch = Stopwatch.createStarted();
		TravelGetAgreementResponse response = processRequest(uuid);
		executionTimeLogger.logExecutionTime(stopwatch);
		return response;
	}

	private TravelGetAgreementResponse processRequest(String uuid) {
		requestLogger.log(uuid);
		TravelGetAgreementCoreCommand coreCommand = dtoConverter.buildCoreCommand(uuid);
		TravelGetAgreementCoreResult coreResult = getAgreementService.getAgreement(coreCommand);
		TravelGetAgreementResponse response = dtoConverter.buildResponse(coreResult);
		responseLogger.log(response);
		return response;
	}

}