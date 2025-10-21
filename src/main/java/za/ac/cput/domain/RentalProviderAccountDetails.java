package za.ac.cput.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "rental_provider_account_details")
public class RentalProviderAccountDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long rentalId;

    @Column(nullable = false)
    private String bankName;

    @Column(nullable = false)
    private String accountHolder;

    @Column(nullable = false)
    private String accountNumber; // Keep String to support alphanumeric formats

    @Column(nullable = false)
    private String accountType; // e.g., Savings, Current

    // === Ownership (either ProUser or BusinessUser) ===
    @OneToOne
    @JoinColumn(name = "pro_user_id")
    private ProUser proUser;

    @OneToOne
    @JoinColumn(name = "business_user_id")
    private BusinessUser businessUser;

    // ===== Constructors =====
    protected RentalProviderAccountDetails() {}

    private RentalProviderAccountDetails(Builder builder) {
        this.rentalId = builder.rentalId;
        this.bankName = builder.bankName;
        this.accountHolder = builder.accountHolder;
        this.accountNumber = builder.accountNumber;
        this.accountType = builder.accountType;
        this.proUser = builder.proUser;
        this.businessUser = builder.businessUser;
    }

    // ===== Getters =====
    public Long getRentalId() { return rentalId; }
    public String getBankName() { return bankName; }
    public String getAccountHolder() { return accountHolder; }
    public String getAccountNumber() { return accountNumber; }
    public String getAccountType() { return accountType; }
    public ProUser getProUser() { return proUser; }
    public BusinessUser getBusinessUser() { return businessUser; }

    @Override
    public String toString() {
        return "RentalProviderAccountDetails{" +
                "rentalId=" + rentalId +
                ", bankName='" + bankName + '\'' +
                ", accountHolder='" + accountHolder + '\'' +
                ", accountNumber='" + accountNumber + '\'' +
                ", accountType='" + accountType + '\'' +
                ", proUserId=" + (proUser != null ? proUser.getProUserId() : "null") +
                ", businessUserId=" + (businessUser != null ? businessUser.getBusinessUserId() : "null") +
                '}';
    }

    // ===== Builder =====
    public static class Builder {
        private Long rentalId;
        private String bankName;
        private String accountHolder;
        private String accountNumber;
        private String accountType;
        private ProUser proUser;
        private BusinessUser businessUser;

        public Builder setRentalId(Long rentalId) { this.rentalId = rentalId; return this; }
        public Builder setBankName(String bankName) { this.bankName = bankName; return this; }
        public Builder setAccountHolder(String accountHolder) { this.accountHolder = accountHolder; return this; }
        public Builder setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; return this; }
        public Builder setAccountType(String accountType) { this.accountType = accountType; return this; }
        public Builder setProUser(ProUser proUser) { this.proUser = proUser; return this; }
        public Builder setBusinessUser(BusinessUser businessUser) { this.businessUser = businessUser; return this; }

        public Builder copy(RentalProviderAccountDetails rental) {
            this.rentalId = rental.rentalId;
            this.bankName = rental.bankName;
            this.accountHolder = rental.accountHolder;
            this.accountNumber = rental.accountNumber;
            this.accountType = rental.accountType;
            this.proUser = rental.proUser;
            this.businessUser = rental.businessUser;
            return this;
        }
        public RentalProviderAccountDetails build() {
            if ((proUser == null && businessUser == null) || (proUser != null && businessUser != null)) {
                throw new IllegalArgumentException("Must link account details to exactly one provider (ProUser OR BusinessUser).");
            }
            return new RentalProviderAccountDetails(this);
        }
    }
}
