package airtel.airtel_service.controller;

import airtel.airtel_service.dto.ValidationRequest;
import airtel.airtel_service.dto.ValidationResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import airtel.airtel_service.service.AirtelService;

@RestController
@RequestMapping("/airtel/api/validation")
public class AirtelBeneficiaryValidationController {

    @Autowired
    private AirtelService service;

    @PostMapping("/validate")
    public ResponseEntity<ValidationResponse> validateBeneficiary(@Valid @RequestBody ValidationRequest request) {
        ValidationResponse response = service.validateBeneficiary(request);

        if ("200".equals(response.getResponseCode())) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

}
