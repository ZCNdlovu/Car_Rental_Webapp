package za.ac.cput.service;

import za.ac.cput.domain.BasicUser;
import za.ac.cput.domain.BusinessUser;

import java.util.List;
import java.util.Optional;

public interface IBusinessUserService extends IService<BusinessUser, Long> {
    List<BusinessUser> findByEmailAndPassword(String email, String password);


    void delete(Long businessUserId);

    Optional<BusinessUser> findByEmail(String email);
    Optional<BusinessUser> findByUsername(String username);

}
