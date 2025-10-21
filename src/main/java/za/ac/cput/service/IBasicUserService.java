package za.ac.cput.service;

import za.ac.cput.domain.BasicUser;

import java.util.List;
import java.util.Optional;

public interface IBasicUserService extends IService<BasicUser, Long> {

    void delete(Long basicUserId);
    List<BasicUser> findByEmailAndPassword(String email, String password);
    Optional<BasicUser> findByUsername(String username);


}
