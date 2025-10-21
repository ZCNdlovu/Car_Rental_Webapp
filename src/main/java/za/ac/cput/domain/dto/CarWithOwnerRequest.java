package za.ac.cput.domain.dto;


import za.ac.cput.domain.CarImage;

import java.math.BigDecimal;

public class CarWithOwnerRequest {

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
    // Owner ids (one of these must be provided)
    private Long proUserId;
    private Long businessUserId;



    public CarWithOwnerRequest() {}

    // All-args constructor (optional)
    public CarWithOwnerRequest(String brand, String model, String type, BigDecimal pricePerDay,
                               Integer seatCapacity, Float bootCapacity, Float engineCapacity,
                               String transmission, String description, String collectionLocation,
                               Boolean isAvailable, Long proUserId, Long businessUserId) {
        this.brand = brand;
        this.model = model;
        this.type = type;
        this.pricePerDay = pricePerDay;
        this.seatCapacity = seatCapacity;
        this.bootCapacity = bootCapacity;
        this.engineCapacity = engineCapacity;
        this.transmission = transmission;
        this.description = description;
        this.collectionLocation = collectionLocation;
        this.isAvailable = isAvailable;
        this.proUserId = proUserId;

    }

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

    public Long getProUserId() {
        return proUserId;
    }

    public void setProUserId(Long proUserId) {
        this.proUserId = proUserId;
    }

    public Long getBusinessUserId() {
        return businessUserId;
    }

    public void setBusinessUserId(Long businessUserId) {
        this.businessUserId = businessUserId;
    }


    // (Generate with IDE — omitted here for brevity)
    // e


}
