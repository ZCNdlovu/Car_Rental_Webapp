package za.ac.cput.service;

import za.ac.cput.domain.ProUser;

import java.util.List;
import java.util.Optional;

public interface IProUserService extends IService<ProUser, Long> {
    Optional<ProUser> findByUsername(String username);
    List<ProUser> findByEmailAndPassword(String email, String password);

    void delete(Long proUserId);

    Optional<ProUser> findByEmail(String email);

}
