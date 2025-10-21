package za.ac.cput.domain.dto;

import za.ac.cput.domain.BusinessUser;
import za.ac.cput.domain.Car;
import za.ac.cput.domain.CarImage;
import za.ac.cput.domain.ProUser;
import java.util.*;


import java.math.BigDecimal;

public class CarWithOwnerDTO {

        private String brand;
        private String model;
        private String type;
        private BigDecimal pricePerDay;
        private Integer seatCapacity;
        private Float bootCapacity;
        private Float engineCapacity;
        private String transmission;
        private String description;
        private String collectionLocation;
        private Boolean isAvailable;
        private String ownerType;
        private String ownerName;

    public CarWithOwnerDTO() {}

    public CarWithOwnerDTO(Car car) {
            this.brand = car.getBrand();
            this.model = car.getModel();
            this.type = car.getType();
            this.pricePerDay = car.getPricePerDay();
            this.seatCapacity = car.getSeatCapacity();
            this.bootCapacity = car.getBootCapacity();
            this.engineCapacity = car.getEngineCapacity();
            this.transmission = car.getTransmission();
            this.description = car.getDescription();
            this.collectionLocation = car.getCollectionLocation();
            this.isAvailable = car.getIsAvailable();
    if (car.getProUser() != null) {
            this.ownerType = "ProUser";
            this.ownerName = car.getProUser().getFirstName() + " " + car.getProUser().getLastName();
        } else if (car.getBusinessUser() != null) {
            this.ownerType = "BusinessUser";
            this.ownerName = car.getBusinessUser().getBusinessName();
        } else {
            this.ownerType = "Unknown";
            this.ownerName = "N/A";
        }
    }

    // Getters / Setters (generate in IDE)

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public BigDecimal getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(BigDecimal pricePerDay) {
        this.pricePerDay = pricePerDay;
    }

    public Integer getSeatCapacity() {
        return seatCapacity;
    }

    public void setSeatCapacity(Integer seatCapacity) {
        this.seatCapacity = seatCapacity;
    }

    public Float getBootCapacity() {
        return bootCapacity;
    }

    public void setBootCapacity(Float bootCapacity) {
        this.bootCapacity = bootCapacity;
    }

    public Float getEngineCapacity() {
        return engineCapacity;
    }

    public void setEngineCapacity(Float engineCapacity) {
        this.engineCapacity = engineCapacity;
    }

    public String getTransmission() {
        return transmission;
    }

    public void setTransmission(String transmission) {
        this.transmission = transmission;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCollectionLocation() {
        return collectionLocation;
    }

    public void setCollectionLocation(String collectionLocation) {
        this.collectionLocation = collectionLocation;
    }

    public Boolean getIsAvailable() {
        return isAvailable;
    }

    public void setIsAvailable(Boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public String getOwnerType() {
        return ownerType;
    }

    public void setOwnerType(String ownerType) {
        this.ownerType = ownerType;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }
}
