package za.ac.cput.service;

import za.ac.cput.domain.CarImage;

public interface ICarImageService extends IService<CarImage, Long>{
  //  byte[] getImageData(Long imageId);
    void delete(Long carId);
}
