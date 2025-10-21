package za.ac.cput.domain;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "business_user")
public class BusinessUser extends User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long businessUserId;

    @Column(nullable = false)
    private String businessName;

    @Column(nullable = false)
    private String businessRegistrationNumber;

    public BusinessUser() {}

    private BusinessUser(Builder builder) {
        super(builder.firstName, builder.lastName, builder.dateOfBirth,
                builder.email, builder.idNumber, builder.username,
                builder.phoneNumber, builder.password, UserType.BUSINESS);
        this.businessUserId = builder.businessUserId;
        this.businessName = builder.businessName;
        this.businessRegistrationNumber = builder.businessRegistrationNumber;
    }

    public Long getBusinessUserId() { return businessUserId; }
    public String getBusinessName() { return businessName; }
    public String getBusinessRegistrationNumber() { return businessRegistrationNumber; }

    // ===== Builder =====
    public static class Builder {
        private Long businessUserId;
        private String firstName;
        private String lastName;
        private LocalDate dateOfBirth;
        private String email;
        private String idNumber;
        private String username;
        private String phoneNumber;
        private String password;
        private String businessName;
        private String businessRegistrationNumber;
        private UserType userType;

        public Builder setBusinessUserId(Long businessUserId) { this.businessUserId = businessUserId; return this; }
        public Builder setFirstName(String firstName) { this.firstName = firstName; return this; }
        public Builder setLastName(String lastName) { this.lastName = lastName; return this; }
        public Builder setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; return this; }
        public Builder setEmail(String email) { this.email = email; return this; }
        public Builder setIdNumber(String idNumber) { this.idNumber = idNumber; return this; }
        public Builder setUsername(String username) { this.username = username; return this; }
        public Builder setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; return this; }
        public Builder setPassword(String password) { this.password = password; return this; }
        public Builder setBusinessName(String businessName) { this.businessName = businessName; return this; }
        public Builder setBusinessRegistrationNumber(String regNumber) { this.businessRegistrationNumber = regNumber; return this; }
        public Builder setUserType(UserType userType) { this.userType = userType; return this; }

        public Builder copy(BusinessUser businessUser){
            this.businessUserId = businessUser.getBusinessUserId();
            this.firstName = businessUser.getFirstName();
            this.lastName = businessUser.getLastName();
            this.dateOfBirth = businessUser.getDateOfBirth();
            this.email = businessUser.getEmail();
            this.idNumber = businessUser.getIdNumber();
            this.username = businessUser.getUsername();
            this.phoneNumber = businessUser.getPhoneNumber();
            this.password = businessUser.getPassword();
            this.businessName = businessUser.getBusinessName();
            this.businessRegistrationNumber = businessUser.getBusinessRegistrationNumber();
            this.userType = businessUser.getUserType();
            return this;
        }
        public BusinessUser build() {
            return new BusinessUser(this);
        }
    }
}
