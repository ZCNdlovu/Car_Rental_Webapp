package za.ac.cput.factory;
import za.ac.cput.domain.*;
import za.ac.cput.domain.RentalProviderAccountDetails;
import za.ac.cput.util.Helper;


public class RentalProviderFactory {

    public static RentalProviderAccountDetails getRentalProvider(String bankName, String accountHolder,
                                                   String accountNumber, String accountType, ProUser proUser, BusinessUser businessUser) {
        if (Helper.isNullOrEmpty(bankName) || Helper.isNullOrEmpty(accountHolder) ||
                Helper.isNullOrEmpty(accountNumber) || Helper.isNullOrEmpty(accountType)
       || proUser == null || businessUser == null ) {
            return null;
        }

        // Create RentalProvider instance using Builder
        return new RentalProviderAccountDetails.Builder()
                .setBankName(bankName)
                .setAccountHolder(accountHolder)
                .setAccountNumber(accountNumber)
                .setAccountType(accountType)
                .setProUser(proUser)
                .setBusinessUser(businessUser)
                .build();
    }
}
