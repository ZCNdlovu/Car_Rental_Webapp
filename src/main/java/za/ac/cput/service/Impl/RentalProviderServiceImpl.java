package za.ac.cput.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.domain.*;
import za.ac.cput.domain.RentalProviderAccountDetails;
import za.ac.cput.repository.RentalProviderRepository;
import za.ac.cput.service.IRentalProviderService;

import java.util.List;
import java.util.Optional;

@Service
public class RentalProviderServiceImpl implements IRentalProviderService {

    private final RentalProviderRepository repository;

    @Autowired
    public RentalProviderServiceImpl(RentalProviderRepository repository) {
        this.repository = repository;
    }

    @Override
    public RentalProviderAccountDetails create(RentalProviderAccountDetails account) {
        return repository.save(account);
    }

    @Override
    public RentalProviderAccountDetails read(Long rentalId) {
        return repository.findById(rentalId).orElse(null);
    }

    @Override
    public RentalProviderAccountDetails update(RentalProviderAccountDetails account) {
        return repository.save(account);
    }

    @Override
    public List<RentalProviderAccountDetails> getAll() {
        return repository.findAll();
    }

    @Override
    public void delete(Long rentalId) {
        repository.deleteById(rentalId);
    }

    @Override
    public List<RentalProviderAccountDetails> findByProUser(ProUser proUser) {
        return repository.findByProUser(proUser);
    }

    @Override
    public List<RentalProviderAccountDetails> findByBusinessUser(BusinessUser businessUser) {
        return repository.findByBusinessUser(businessUser);
    }
}
