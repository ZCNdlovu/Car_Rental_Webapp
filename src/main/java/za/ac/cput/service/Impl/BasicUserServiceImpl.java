package za.ac.cput.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.domain.BasicUser;
import za.ac.cput.domain.UserType;
import za.ac.cput.repository.BasicUserRepository;
import za.ac.cput.service.*;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class BasicUserServiceImpl implements IBasicUserService {

    private BasicUserRepository repository;

    @Autowired
    public BasicUserServiceImpl(BasicUserRepository repository) {
        this.repository = repository;
    }

    @Override
    public BasicUser create(BasicUser basicUser) {
        basicUser.setUserType(UserType.BASIC);
        return repository.save(basicUser);
    }

    @Override
    public BasicUser read(Long basicUserId) {
        return repository.findById(basicUserId).orElse(null);
    }

    @Override
    public BasicUser update(BasicUser basicUser) {
        if (basicUser.getBasicUserId() == null) {
            throw new IllegalArgumentException("Cannot update BasicUser without an ID");
        }
        if (repository.existsById(basicUser.getBasicUserId())) {
            return repository.save(basicUser); // ✅ this is UPDATE
        }
        return null;
    }

    @Override
    public List<BasicUser> getAll() {
        return repository.findAll();
    }
    @Override
    public void delete(Long basicUserId) {
        repository.deleteById(basicUserId);
    }

    @Override
    public Optional<BasicUser> findByUsername(String username) {
        return repository.findByUsername(username);
    }

    @Override
    public List<BasicUser> findByEmailAndPassword(String email, String password) {
        return repository.findByEmailAndPassword(email, password);
    }

}
