package airtel.airtel_service.service;

import airtel.airtel_service.dto.ValidationRequest;
import airtel.airtel_service.dto.ValidationResponse;
import airtel.airtel_service.entities.AirtelBeneficiary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import airtel.airtel_service.repository.AirtelRepo;

import java.util.Optional;

@Service
public class AirtelService {

    @Autowired
    private AirtelRepo repository;




    public ValidationResponse validateBeneficiary(ValidationRequest request) {


        Optional<AirtelBeneficiary> beneficiaryOpt = repository.findByBeneMsisdnAndDestinationCountry(request.getMsisdn(), request.getCountry());

        if (beneficiaryOpt.isPresent()) {
            AirtelBeneficiary beneficiary = beneficiaryOpt.get();
            if (beneficiary.getIsActive()) {
                return new ValidationResponse(
                        "200",
                        "Validation successful",
                        beneficiary.getBeneficiaryName()
                );
            } else {
                return new ValidationResponse(
                        "404",
                        "Beneficiary is inactive",
                        null
                );
            }
        } else {
            return new ValidationResponse(
                    "404",
                    "Beneficiary not found",
                    null
            );
        }
    }


}
