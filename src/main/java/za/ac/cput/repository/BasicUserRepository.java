package za.ac.cput.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import za.ac.cput.domain.BasicUser;

@Repository
public interface BasicUserRepository extends JpaRepository<BasicUser, Long> {
    List<BasicUser> findByEmailAndPassword(String email, String password);
    Optional<BasicUser> findByUsername(String username);


}
