package za.ac.cput.service;

import za.ac.cput.domain.*;
import java.util.*;

public interface ICarService extends IService<Car, Long> {

    // Car image operations
    byte[] getImageData(Long imageId);
    void delete(Long carId);
    Set<Car> findByProUser(ProUser proUser);
    Set<Car> findByBusinessUser(BusinessUser businessUser);



}
