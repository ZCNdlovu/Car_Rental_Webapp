package za.ac.cput.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.domain.BasicUser;
import za.ac.cput.domain.BusinessUser;
import za.ac.cput.domain.UserType;
import za.ac.cput.repository.BusinessUserRepository;
import za.ac.cput.service.IBusinessUserService;

import java.util.List;
import java.util.Optional;

@Service
public class BusinessUserServiceImpl implements IBusinessUserService {

    private  BusinessUserRepository repository;

    @Autowired
    public BusinessUserServiceImpl(BusinessUserRepository repository) {
        this.repository = repository;
    }

    @Override
    public BusinessUser create(BusinessUser user) {
        user.setUserType(UserType.BUSINESS);
        return repository.save(user);
    }

    @Override
    public BusinessUser read(Long businessUserId) {
        return repository.findById(businessUserId).orElse(null);
    }

    @Override
    public BusinessUser update(BusinessUser user) {
        if (user.getBusinessUserId() == null) {
            throw new IllegalArgumentException("Cannot update BusinessUser without an ID");
        }
        if (repository.existsById(user.getBusinessUserId())) {
            return repository.save(user); // ✅ this is UPDATE
        }
        return null;
    }

    @Override
    public List<BusinessUser> getAll() {
        return repository.findAll();
    }

    @Override
    public void delete(Long businessUserId) {
        repository.deleteById(businessUserId);
    }

    @Override
    public Optional<BusinessUser> findByEmail(String email) {
        return repository.findByEmail(email);
    }
    @Override
    public Optional<BusinessUser> findByUsername(String username) {
        return repository.findByUsername(username);
    }
    @Override
    public List<BusinessUser> findByEmailAndPassword(String email, String password) {
        return repository.findByEmailAndPassword(email, password);

  }
}
