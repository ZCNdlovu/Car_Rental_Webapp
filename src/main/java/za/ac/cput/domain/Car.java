package za.ac.cput.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.*;

@Entity
@Table(name = "car")
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long carId;

    @OneToMany(mappedBy = "car", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<CarImage> images = new HashSet<>(); // car photo stored as BLOB

    @Column(nullable = false)
    private String brand;

    @Column(nullable = false)
    private String model;

    @Column(nullable = false)
    private String type; // e.g., SUV, Sedan, Hatchback

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal pricePerDay;

    @Column(nullable = false)
    private int seatCapacity;

    @Column(nullable = false)
    private float bootCapacity; // liters

    @Column(nullable = false)
    private float engineCapacity; // e.g., 1.6, 2.0, etc.

    @Column(nullable = false)
    private String transmission; // e.g., Automatic, Manual

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private String collectionLocation;

    @Column(nullable = false)
    private Boolean isAvailable = true;

    // === Ownership (either ProUser or BusinessUser) ===
    @ManyToOne(optional = true, fetch = FetchType.LAZY)
    @JoinColumn(name = "pro_user_id", nullable = true)
    private ProUser proUser;

    @ManyToOne(optional = true, fetch = FetchType.LAZY)
    @JoinColumn(name = "business_user_id", nullable = true)
    private BusinessUser businessUser;

    // ===== Constructors =====
    protected Car() {}

    private Car(Builder builder) {
        this.carId = builder.carId;
        this.images = builder.images;
        this.brand = builder.brand;
        this.model = builder.model;
        this.type = builder.type;
        this.pricePerDay = builder.pricePerDay;
        this.seatCapacity = builder.seatCapacity;
        this.bootCapacity = builder.bootCapacity;
        this.engineCapacity = builder.engineCapacity;
        this.transmission = builder.transmission;
        this.description = builder.description;
        this.collectionLocation = builder.collectionLocation;
        this.isAvailable = builder.isAvailable != null ? builder.isAvailable : true;
        this.proUser = builder.proUser;
        this.businessUser = builder.businessUser;
    }

    // ===== Getters =====
    public Long getCarId() { return carId; }
    public Set<CarImage> getImage() { return images; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public String getType() { return type; }
    public BigDecimal getPricePerDay() { return pricePerDay; }
    public int getSeatCapacity() { return seatCapacity; }
    public float getBootCapacity() { return bootCapacity; }
    public float getEngineCapacity() { return engineCapacity; }
    public String getTransmission() { return transmission; }
    public String getDescription() { return description; }
    public String getCollectionLocation() { return collectionLocation; }
    public Boolean getIsAvailable() { return isAvailable; }
    public ProUser getProUser() { return proUser; }
    public BusinessUser getBusinessUser() { return businessUser; }

    // ===== Car Availability Methods =====
    public void markAsUnavailable() { this.isAvailable = false; }
    public void markAsAvailable() { this.isAvailable = true; }

    @Override
    public String toString() {
        return "Car{" +
                "carId=" + carId +
                ", images='" + images + '\'' +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", type='" + type + '\'' +
                ", pricePerDay=" + pricePerDay +
                ", seatCapacity=" + seatCapacity +
                ", bootCapacity=" + bootCapacity +
                ", engineCapacity=" + engineCapacity +
                ", transmission='" + transmission + '\'' +
                ", collectionLocation='" + collectionLocation + '\'' +
                ", isAvailable=" + isAvailable +
                ", proUserId=" + (proUser != null ? proUser.getProUserId() : "null") +
                ", businessUserId=" + (businessUser != null ? businessUser.getBusinessUserId() : "null") +
                '}';
    }

    // ===== Builder =====
    public static class Builder {
        private Long carId;
        private Set<CarImage> images;
        private String brand;
        private String model;
        private String type;
        private BigDecimal pricePerDay;
        private int seatCapacity;
        private float bootCapacity;
        private float engineCapacity;
        private String transmission;
        private String description;
        private String collectionLocation;
        private Boolean isAvailable;
        private ProUser proUser;
        private BusinessUser businessUser;

        public Builder setCarId(Long carId) { this.carId = carId; return this; }
        public Builder setImage(Set<CarImage> images) { this.images = images; return this; }
        public Builder setBrand(String brand) { this.brand = brand; return this; }
        public Builder setModel(String model) { this.model = model; return this; }
        public Builder setType(String type) { this.type = type; return this; }
        public Builder setPricePerDay(BigDecimal pricePerDay) { this.pricePerDay = pricePerDay; return this; }
        public Builder setSeatCapacity(int seatCapacity) { this.seatCapacity = seatCapacity; return this; }
        public Builder setBootCapacity(float bootCapacity) { this.bootCapacity = bootCapacity; return this; }
        public Builder setEngineCapacity(float engineCapacity) { this.engineCapacity = engineCapacity; return this; }
        public Builder setTransmission(String transmission) { this.transmission = transmission; return this; }
        public Builder setDescription(String description) { this.description = description; return this; }
        public Builder setCollectionLocation(String collectionLocation) { this.collectionLocation = collectionLocation; return this; }
        public Builder setIsAvailable(Boolean isAvailable) { this.isAvailable = isAvailable; return this; }
        public Builder setProUser(ProUser proUser) { this.proUser = proUser; return this; }
        public Builder setBusinessUser(BusinessUser businessUser) { this.businessUser = businessUser; return this; }

        public Builder copy(Car car){
            this.carId = car.carId;
            this.images = car.images;
            this.brand = car.brand;
            this.model = car.model;
            this.type = car.type;
            this.pricePerDay = car.pricePerDay;
            this.seatCapacity = car.seatCapacity;
            this.bootCapacity = car.bootCapacity;
            this.engineCapacity = car.engineCapacity;
            this.transmission = car.transmission;
            this.description = car.description;
            this.collectionLocation = car.collectionLocation;
            this.isAvailable = car.isAvailable;
            this.proUser = car.proUser;
            this.businessUser = car.businessUser;
            return this;
        }
        public Car build() {
                if (proUser != null && businessUser != null) {
                    throw new IllegalStateException("A car cannot be owned by both ProUser and BusinessUser.");
                }

            return new Car(this);
        }
    }
}
