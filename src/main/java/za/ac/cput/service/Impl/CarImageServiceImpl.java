package za.ac.cput.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.domain.Car;
import za.ac.cput.domain.CarImage;
import za.ac.cput.repository.CarImageRepository;
import za.ac.cput.repository.CarRepository;
import za.ac.cput.service.ICarImageService;

import java.util.List;
@Service
public class CarImageServiceImpl implements ICarImageService {

    private final CarImageRepository repository;

    @Autowired
    public CarImageServiceImpl(CarImageRepository repository) {
        this.repository = repository;
    }

    @Override
    public CarImage create(CarImage carImage) {
        return repository.save(carImage);
    }

    @Override
    public CarImage read(Long carImageId) {
        return repository.findById(carImageId).orElse(null);
    }

    @Override
    public CarImage update(CarImage carImage) {
        return repository.save(carImage);
    }

    @Override
    public List<CarImage> getAll() {
        return repository.findAll();
    }

    @Override
    public void delete(Long carImageId) {
        repository.deleteById(carImageId);
    }

}
