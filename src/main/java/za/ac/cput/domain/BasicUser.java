package za.ac.cput.domain;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "basic_users")
public class BasicUser extends User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long basicUserId;

    protected BasicUser() {}

    private BasicUser(Builder builder) {
        super(builder.firstName, builder.lastName, builder.dateOfBirth,
                builder.email, builder.idNumber, builder.username,
                builder.phoneNumber, builder.password, UserType.BASIC);
        this.basicUserId = builder.basicUserId;
    }

    public Long getBasicUserId() {
        return basicUserId;
    }

    // ===== Builder =====
    public static class Builder {
        private Long basicUserId;
        private String firstName;
        private String lastName;
        private LocalDate dateOfBirth;
        private String email;
        private String idNumber;
        private String username;
        private String phoneNumber;
        private String password;
        private UserType userType;

        public Builder setBasicUserId(Long basicUserId) { this.basicUserId = basicUserId; return this; }
        public Builder setFirstName(String firstName) { this.firstName = firstName; return this; }
        public Builder setLastName(String lastName) { this.lastName = lastName; return this; }
        public Builder setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; return this; }
        public Builder setEmail(String email) { this.email = email; return this; }
        public Builder setIdNumber(String idNumber) { this.idNumber = idNumber; return this; }
        public Builder setUsername(String username) { this.username = username; return this; }
        public Builder setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; return this; }
        public Builder setPassword(String password) { this.password = password; return this; }
public Builder setUserType(UserType userType) { this.userType = userType; return this; }

        public Builder copy(BasicUser basicUser){
            this.basicUserId = basicUser.getBasicUserId();
            this.firstName = basicUser.getFirstName();
            this.lastName = basicUser.getLastName();
            this.dateOfBirth = basicUser.getDateOfBirth();
            this.email = basicUser.getEmail();
            this.idNumber = basicUser.getIdNumber();
            this.username = basicUser.getUsername();
            this.phoneNumber = basicUser.getPhoneNumber();
            this.password = basicUser.getPassword();
            this.userType = basicUser.getUserType();
            return this;

        }

        public BasicUser build() {
            return new BasicUser(this);
        }
    }
}
