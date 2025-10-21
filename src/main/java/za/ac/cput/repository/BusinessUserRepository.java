package za.ac.cput.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.ac.cput.domain.BusinessUser;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BusinessUserRepository extends JpaRepository<BusinessUser, Long> {

    List<BusinessUser> findByEmailAndPassword(String email, String password);
    Optional<BusinessUser> findByEmail(String email);
    Optional<BusinessUser> findByUsername(String username);

}
