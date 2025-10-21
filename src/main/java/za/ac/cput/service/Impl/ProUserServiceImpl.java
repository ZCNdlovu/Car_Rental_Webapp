package za.ac.cput.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.domain.BusinessUser;
import za.ac.cput.domain.ProUser;
import za.ac.cput.domain.UserType;
import za.ac.cput.repository.ProUserRepository;
import za.ac.cput.service.IProUserService;

import java.util.List;
import java.util.Optional;

@Service
public class ProUserServiceImpl implements IProUserService {

    private final ProUserRepository repository;

    @Autowired
    public ProUserServiceImpl(ProUserRepository repository) {
        this.repository = repository;
    }

    @Override
    public ProUser create(ProUser user) {
        user.setUserType(UserType.PRO);
        return repository.save(user);
    }

    @Override
    public ProUser read(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public ProUser update(ProUser proUser) {
        if (proUser.getProUserId() == null) {
            throw new IllegalArgumentException("Cannot update ProUser without an ID");
        }
        if (repository.existsById(proUser.getProUserId())) {
            return repository.save(proUser); // ✅ this is UPDATE
        }
        return null;
    }

    @Override
    public List<ProUser> getAll() {
        return repository.findAll();
    }

    @Override
    public void delete(Long proUserId) {
        repository.deleteById(proUserId);
    }

    @Override
    public Optional<ProUser> findByEmail(String email) {
        return repository.findByEmail(email);
    }
    @Override
    public Optional<ProUser> findByUsername(String username) {
        return repository.findByUsername(username);
    }
    @Override
    public List<ProUser> findByEmailAndPassword(String email, String password) {
        return repository.findByEmailAndPassword(email, password);

    }

}
