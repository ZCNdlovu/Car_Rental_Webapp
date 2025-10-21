package za.ac.cput.factory;

import za.ac.cput.domain.BusinessUser;
import za.ac.cput.domain.UserType;
import za.ac.cput.util.Helper;

public class BusinessUserFactory {

    public static BusinessUser getBusinessUser(String firstName, String lastName, String dateOfBirth,
                                               String email, String idNumber, String username,
                                               String phoneNumber, String password, UserType userType,
                                                String businessName,
                                               String businessRegistrationNumber) {
        if (Helper.isNullOrEmpty(firstName) || Helper.isNullOrEmpty(lastName) || Helper.isNullOrEmpty(email) ||
                Helper.isNullOrEmpty(idNumber) || Helper.isNullOrEmpty(username) || Helper.isNullOrEmpty(phoneNumber) ||
                Helper.isNullOrEmpty(password) || Helper.isNullOrEmpty(businessName) || Helper.isNullOrEmpty(businessRegistrationNumber)) {
            return null;
        }

        // Create BusinessUser instance using Builder
        return new BusinessUser.Builder()
                .setFirstName(firstName)
                .setLastName(lastName)
                .setDateOfBirth(Helper.getDateOfBirth(idNumber))
                .setEmail(email)
                .setIdNumber(idNumber)
                .setUsername(username)
                .setPhoneNumber(phoneNumber)
                .setPassword(password)
                .setUserType(userType)
                .setBusinessName(businessName)
                .setBusinessRegistrationNumber(businessRegistrationNumber)
                .build();
    }
}
