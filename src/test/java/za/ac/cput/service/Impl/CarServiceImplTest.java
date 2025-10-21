package za.ac.cput.service.Impl;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import za.ac.cput.domain.*;
import za.ac.cput.service.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class CarServiceImplTest {

    @Autowired
    private ICarService carService;

    private static BusinessUser owner;

    private static ProUser owner2;

    private static Car car;

    private static byte[] readImageFile(String filePath) {
        try {
            Path path = Paths.get(filePath);
            return Files.readAllBytes(path);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    @BeforeAll
    static void setUp(@Autowired IBusinessUserService businessUserService, @Autowired IProUserService proUserService,
               @Autowired ICarService carService) {


        // Read the image file from your PC
        byte[] imageData = readImageFile("C:/path/to/your/image/BMW-X5.jfif");

        // Create a new CarImage object from the image data
        CarImage carImage = new CarImage();
        if (imageData != null) {
            carImage.setImageData(imageData);
        }

        // Create a Set to hold the images
        Set<CarImage> images = new HashSet<>();
        if (carImage.getImageData() != null) {
            images.add(carImage);
        }
        // Create a BusinessUser who owns cars
        owner = new BusinessUser.Builder()
                .setBusinessName("Auto Rentals")
                .setBusinessRegistrationNumber("BRN12345")
                .setFirstName("Alice")
                .setLastName("Smith")
                .setEmail("alice.smith@autorentals.com")
                .setUsername("autorental")
                .setPassword("securepass")
                .setUserType(UserType.BUSINESS)
                .setPhoneNumber("0723456789")
                .build();
        owner = businessUserService.create(owner);

        owner2 = new ProUser.Builder()
                .setFirstName("Zama")
                .setLastName("Ndlovu")
                .setEmail("zama.ndlovu@autorentals.com")
                .setUsername("zcndlovu")
                .setPassword("zama50087")
                .setPhoneNumber("07177456628")
                .setUserType(UserType.PRO)
                .build();
        owner2 = proUserService.create(owner2);
        // Create a Car
        car = new Car.Builder()
                .setImage(images)
                .setBrand("BMW")
                .setModel("X5")
                .setType("SUV")
                .setPricePerDay(BigDecimal.valueOf(1200))
                .setSeatCapacity(5)
                .setBootCapacity(550.0f)
                .setEngineCapacity(3.0f)
                .setTransmission("Automatic")
                .setDescription("Luxury SUV with premium features")
                .setCollectionLocation("Johannesburg")
                .setIsAvailable(true)
                .setProUser(owner2 )
                .build();
        car = carService.create(car);
    }

    @Test
    @Order(1)
    void create() {
        assertNotNull(car);
        assertNotNull(car.getCarId());
        assertEquals("BMW", car.getBrand());
        assertNotNull(car.getImage());
        System.out.println("Created car: " + car);
    }

    @Test
    @Order(2)
    void read() {
        Car readCar = carService.read(car.getCarId());
        assertNotNull(readCar);
        assertEquals(car.getCarId(), readCar.getCarId());
    }

    @Test
    @Order(3)
    void update() {
        Car updated = new Car.Builder()
                .copy(car)
                .setModel("X6") // change model
                .build();

        Car result = carService.update(updated);
        assertNotNull(result);
        assertEquals("X6", result.getModel());

        car = result;
    }

    @Test
    @Order(4)
    void getAll() {
        List<Car> cars = carService.getAll();
        assertNotNull(cars);
        assertFalse(cars.isEmpty());
        System.out.println("Total cars: " + cars.size());
    }

    @Test
    @Order(7)
    void delete() {
        carService.delete(car.getCarId());
        Car deleted = carService.read(car.getCarId());
        assertNull(deleted);
    }

}