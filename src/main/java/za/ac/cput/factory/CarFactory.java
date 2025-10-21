package za.ac.cput.factory;


import za.ac.cput.domain.BusinessUser;
import za.ac.cput.domain.Car;
import za.ac.cput.domain.CarImage;
import za.ac.cput.domain.ProUser;
import za.ac.cput.util.Helper;

import java.math.BigDecimal;
import java.util.Set;

public class CarFactory {

    public static Car getCar(Set<CarImage> images, String brand, String model, String type,
                             BigDecimal pricePerDay, int seatCapacity, float bootCapacity,
                             float engineCapacity, String transmission, String description,
                             String collectionLocation, Boolean isAvailable, ProUser proUser, BusinessUser businessUser) {
        if (Helper.isNullOrEmpty(brand) || Helper.isNullOrEmpty(model) ||
                !Helper.isPositive(pricePerDay) || seatCapacity <= 0 || bootCapacity <= 0 || engineCapacity <= 0 ||
                Helper.isNullOrEmpty(transmission) || Helper.isNullOrEmpty(description) || Helper.isNullOrEmpty(collectionLocation) ||
                proUser != null && businessUser != null) {
            return null;
        }


        // Create Car instance using Builder
        return new Car.Builder()
                .setImage(images)
                .setBrand(brand)
                .setModel(model)
                .setType(type)
                .setPricePerDay(pricePerDay)
                .setSeatCapacity(seatCapacity)
                .setBootCapacity(bootCapacity)
                .setEngineCapacity(engineCapacity)
                .setTransmission(transmission)
                .setDescription(description)
                .setCollectionLocation(collectionLocation)
                .setIsAvailable(isAvailable != null ? isAvailable : true)
                .setProUser(proUser)
                .setBusinessUser(businessUser)
                .build();
    }
}

