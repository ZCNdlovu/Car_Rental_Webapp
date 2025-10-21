package za.ac.cput.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import za.ac.cput.domain.*;
import za.ac.cput.domain.dto.CarWithOwnerDTO;
import za.ac.cput.domain.dto.CarWithOwnerRequest;
import za.ac.cput.repository.CarImageRepository;
import za.ac.cput.service.*;
import java.util.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/car")
public class CarController {

    private final ICarService carService;
    private final IProUserService proUserService;
private final IBusinessUserService businessUserService;
private final ICarImageService carImageService;

    @Autowired
    public CarController(ICarService carService,
                         IProUserService proUserService, IBusinessUserService businessUserService,
                         ICarImageService carImageService) {
        this.carService = carService;
        this.proUserService = proUserService;
        this.businessUserService = businessUserService;
        this.carImageService = carImageService;
    }

    // ==== CRUD Endpoints ====

    @PostMapping("/create")
    public ResponseEntity<Car> createCar(@RequestBody Car car) {
        Car created = carService.create(car);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/read/{id}")
    public ResponseEntity<Car> readCar(@PathVariable Long id) {
        Car car = carService.read(id);
        return car != null
                ? ResponseEntity.ok(car)
                : ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PutMapping("/update")
    public ResponseEntity<Car> updateCar(@RequestBody Car car) {
        Car updated = carService.update(car);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Car>> getAllCars() {
        return ResponseEntity.ok(carService.getAll());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteCar(@PathVariable Long id) {
        carService.delete(id);
        return ResponseEntity.ok().build();

    }
    @PostMapping("/add")
    public ResponseEntity<?> addCar( @RequestPart("car") String carJson,
                                     @RequestPart(value = "carImage", required = false) MultipartFile[] carImages
    ) {
        try{
        ObjectMapper mapper = new ObjectMapper();
        CarWithOwnerRequest request = mapper.readValue(carJson, CarWithOwnerRequest.class);

        // Step 1: Load the owner (ProUser OR BusinessUser)
        ProUser proUser = null;
        BusinessUser businessUser = null;

        if (request.getProUserId() != null) {
            proUser = proUserService.read(request.getProUserId());
            if (proUser == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("ProUser not found with ID: " + request.getProUserId());
            }
        } else if (request.getBusinessUserId() != null) {
            businessUser = businessUserService.read(request.getBusinessUserId());
            if (businessUser == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("BusinessUser not found with ID: " + request.getBusinessUserId());
            }
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Either proUserId or businessUserId must be provided.");
        }

        // Step 2: Create the Car entity
        Car.Builder builder = new Car.Builder()
                .setBrand(request.getBrand())
                .setModel(request.getModel())
                .setType(request.getType())
                .setPricePerDay(request.getPricePerDay())
                .setSeatCapacity(request.getSeatCapacity())
                .setBootCapacity(request.getBootCapacity())
                .setEngineCapacity(request.getEngineCapacity())
                .setTransmission(request.getTransmission())
                .setDescription(request.getDescription())
                .setCollectionLocation(request.getCollectionLocation())
                .setIsAvailable(request.getIsAvailable() != null ? request.getIsAvailable() : true)
                .setProUser(proUser)
                .setBusinessUser(businessUser);

       Car carToSave = builder.build();
        Car savedCar = carService.create(carToSave);

            if (carImages != null) {
                for (MultipartFile mf : carImages) {
                    if (mf != null && !mf.isEmpty()) {
                        CarImage ci = new CarImage(mf.getBytes(), savedCar);
                        // If you created CarImageRepository:
                         carImageService.create(ci);
                        // Or if carService has method to save images, use that instead.
                    }
                }
            }


        // Step 4: Return DTO with owner info
        return ResponseEntity.ok(new CarWithOwnerDTO(savedCar));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error adding car: " + e.getMessage());
        }
    }

    @GetMapping("/findByProUser/{proUserId}")
    public ResponseEntity<?> findByProUser(@PathVariable Long proUserId) {
        ProUser proUser = proUserService.read(proUserId);

        if (proUser == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("ProUser not found with ID: " + proUserId);
        }

        Set<Car> cars = carService.findByProUser(proUser);

        if (cars.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No cars found for ProUser with ID: " + proUserId);
        }

        List<CarWithOwnerDTO> carsWithOwner = cars.stream()
                .map(CarWithOwnerDTO::new)
                .toList();

        return ResponseEntity.ok(carsWithOwner);
    }

    @GetMapping("/findByBusinessUser/{businessUserId}")
    public ResponseEntity<?> findByBusinessUser(@PathVariable Long businessUserId) {
        BusinessUser businessUser = businessUserService.read(businessUserId);

        if (businessUser == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("BusinessUser not found with ID: " + businessUserId);
        }

        Set<Car> cars = carService.findByBusinessUser(businessUser);

        if (cars.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No cars found for BusinessUser with ID: " + businessUserId);
        }

        List<CarWithOwnerDTO> carsWithOwner = cars.stream()
                .map(CarWithOwnerDTO::new)
                .toList();

        return ResponseEntity.ok(carsWithOwner);
    }

    @GetMapping("/image/{imageId}")
    public ResponseEntity<byte[]> getCarImage(@PathVariable Long imageId) {
        try {
            byte[] imageData = carService.getImageData(imageId);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.IMAGE_JPEG);
            return new ResponseEntity<>(imageData, headers, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
