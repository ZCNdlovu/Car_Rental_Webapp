package za.ac.cput.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "car_image")
public class CarImage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Lob
    @Column(
            nullable = false,
            columnDefinition = "LONGBLOB" // <-- Forces MySQL to use the large type
    )
    private byte[] imageData;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "car_id", nullable = false)
    private Car car;

    // Default constructor
    protected CarImage() {}

    // Constructor
    public CarImage(byte[] imageData, Car car) {
        this.imageData = imageData;
        this.car = car;
    }


    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public byte[] getImageData() { return imageData; }
    public void setImageData(byte[] imageData) { this.imageData = imageData; }
    public Car getCar() { return car; }
    public void setCar(Car car) { this.car = car; }
}
