package za.ac.cput.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.ac.cput.domain.*;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
    Set<Car> findByProUser(ProUser proUser);
    Set<Car> findByBusinessUser(BusinessUser businessUser);



}
