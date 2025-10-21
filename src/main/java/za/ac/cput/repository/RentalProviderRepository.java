package za.ac.cput.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.ac.cput.domain.*;
import za.ac.cput.domain.RentalProviderAccountDetails;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RentalProviderRepository extends JpaRepository<RentalProviderAccountDetails, Long> {
    List<RentalProviderAccountDetails> findByProUser(ProUser proUser);
    List<RentalProviderAccountDetails> findByBusinessUser(BusinessUser businessUser);
//    Optional<RentalProviderAccountDetails> findById(Long rentalId); // ProUser or BusinessUser

}
