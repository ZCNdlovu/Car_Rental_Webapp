package za.ac.cput.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.ac.cput.domain.ProUser;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProUserRepository extends JpaRepository<ProUser, Long> {
    Optional<ProUser> findByUsername(String username);
    List<ProUser> findByEmailAndPassword(String email, String password);
    Optional<ProUser> findByEmail(String email);

}
