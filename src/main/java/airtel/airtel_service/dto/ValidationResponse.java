package airtel.airtel_service.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ValidationResponse {
    private String responseCode;
    private String responseMessage;
    private String receiverName;
}
