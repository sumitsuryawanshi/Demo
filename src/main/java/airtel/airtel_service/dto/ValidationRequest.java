package airtel.airtel_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Data
public class ValidationRequest {
    @NotBlank(message = "MSISDN is required")
    @Pattern(regexp = "^[0-9]{10,15}$", message = "MSISDN must be 10-15 digits")
    private String msisdn;

    @NotBlank(message = "Country is required")
    @Pattern(regexp = "^[A-Z]{2,5}$", message = "Country must be 2-5 uppercase letters")
    private String country;
}
