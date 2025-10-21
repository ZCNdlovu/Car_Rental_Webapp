package za.ac.cput.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import za.ac.cput.domain.CarImage;

/**
 * Repository interface for managing CarImage entities.
 * This provides methods to perform CRUD operations on the car_image table.
 */
public interface CarImageRepository extends JpaRepository<CarImage, Long> {
}
