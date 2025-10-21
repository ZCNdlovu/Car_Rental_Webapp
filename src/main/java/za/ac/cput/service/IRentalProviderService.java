package za.ac.cput.service;

import za.ac.cput.domain.*;
import za.ac.cput.domain.RentalProviderAccountDetails;

import java.util.List;
import java.util.Optional;

public interface IRentalProviderService extends IService<RentalProviderAccountDetails, Long> {
    void delete(Long rentalId);
    List<RentalProviderAccountDetails> findByProUser(ProUser proUser);
    List<RentalProviderAccountDetails> findByBusinessUser(BusinessUser businessUser); // ProUser or BusinessUser

}
