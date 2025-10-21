package za.ac.cput.domain;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "pro_user")
public class ProUser extends User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long proUserId;

    public ProUser() {}

    private ProUser(Builder builder) {
        super(builder.firstName, builder.lastName, builder.dateOfBirth,
                builder.email, builder.idNumber, builder.username,
                builder.phoneNumber, builder.password, UserType.PRO);
        this.proUserId = builder.proUserId;
    }

    public Long getProUserId() {
        return proUserId;
    }

    // ===== Builder =====
    public static class Builder {
        private Long proUserId;
        private String firstName;
        private String lastName;
        private LocalDate dateOfBirth;
        private String email;
        private String idNumber;
        private String username;
        private String phoneNumber;
        private String password;
        private UserType userType;

        public Builder setProUserId(Long proUserId) { this.proUserId = proUserId; return this; }
        public Builder setFirstName(String firstName) { this.firstName = firstName; return this; }
        public Builder setLastName(String lastName) { this.lastName = lastName; return this; }
        public Builder setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; return this; }
        public Builder setEmail(String email) { this.email = email; return this; }
        public Builder setIdNumber(String idNumber) { this.idNumber = idNumber; return this; }
        public Builder setUsername(String username) { this.username = username; return this; }
        public Builder setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; return this; }
        public Builder setPassword(String password) { this.password = password; return this; }
        public Builder setUserType(UserType userType) { this.userType = userType; return this; }

        public Builder copy(ProUser proUser){
            this.proUserId = proUser.getProUserId();
            this.firstName = proUser.getFirstName();
            this.lastName = proUser.getLastName();
            this.dateOfBirth = proUser.getDateOfBirth();
            this.email = proUser.getEmail();
            this.idNumber = proUser.getIdNumber();
            this.username = proUser.getUsername();
            this.phoneNumber = proUser.getPhoneNumber();
            this.password = proUser.getPassword();
            this.userType = proUser.getUserType();
            return this;

        }
        public ProUser build() {
            return new ProUser(this);
        }
    }
}
