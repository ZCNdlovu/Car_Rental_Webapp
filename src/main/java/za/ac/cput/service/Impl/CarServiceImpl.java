package za.ac.cput.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.domain.*;
import za.ac.cput.repository.CarImageRepository;
import za.ac.cput.repository.CarRepository;
import za.ac.cput.service.ICarService;

import java.util.*;

@Service
public class CarServiceImpl implements ICarService {

    private final CarRepository repository;
    private final CarImageRepository repo;

    @Autowired
    public CarServiceImpl(CarRepository repository, CarImageRepository repo) {
        this.repository = repository;
        this.repo = repo;
    }

    @Override
    public Car create(Car car) {
        return repository.save(car);
    }

    @Override
    public Car read(Long carId) {
        return repository.findById(carId).orElse(null);
    }

    @Override
    public Car update(Car car) {
        return repository.save(car);
    }

    @Override
    public List<Car> getAll() {
        return repository.findAll();
    }

    @Override
    public void delete(Long carId) {
        repository.deleteById(carId);
    }

    @Override
    public Set<Car> findByProUser(ProUser proUser) {
        return repository.findByProUser(proUser);
    }
    @Override
    public Set<Car> findByBusinessUser(BusinessUser businessUser) {
        return repository.findByBusinessUser(businessUser);
    }
    @Override
    public byte[] getImageData(Long imageId){
        // The findById method returns an Optional, so you must handle it.
        Optional<CarImage> optionalCarImage = repo.findById(imageId);
        if (optionalCarImage.isPresent()) {
            return optionalCarImage.get().getImageData();
        } else {
            // Throw a custom exception to be handled by the controller
            throw new RuntimeException("Car image not found with ID: " + imageId);
        }
    }
}

