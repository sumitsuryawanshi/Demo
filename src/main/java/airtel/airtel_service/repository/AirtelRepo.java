package airtel.airtel_service.repository;

import airtel.airtel_service.entities.AirtelBeneficiary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AirtelRepo extends JpaRepository<AirtelBeneficiary,Long> {
    // Find by MSISDN and Country (for validation)
    Optional<AirtelBeneficiary> findByBeneMsisdnAndDestinationCountry(String beneMsisdn, String destinationCountry);

    // Find all active beneficiaries
    List<AirtelBeneficiary> findByIsActiveTrue();

    // Find by MSISDN (for CRUD operations)
    Optional<AirtelBeneficiary> findByBeneMsisdn(String beneMsisdn);

    // Find by country
    List<AirtelBeneficiary> findByDestinationCountry(String destinationCountry);
}
