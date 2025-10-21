package za.ac.cput.factory;

import za.ac.cput.domain.BasicUser;
import za.ac.cput.domain.UserType;
import za.ac.cput.util.Helper;

import java.time.LocalDate;

public class BasicUserFactory {

    public static BasicUser getBasicUser(String firstName, String lastName,String dateOfBirth,
                                         String email, String idNumber, String username,
                                         String phoneNumber, String password, UserType userType) {
        if (Helper.isNullOrEmpty(firstName) || Helper.isNullOrEmpty(lastName) || Helper.isNullOrEmpty(email) ||
                Helper.isNullOrEmpty(idNumber) || Helper.isNullOrEmpty(username) || Helper.isNullOrEmpty(phoneNumber) ||
                Helper.isNullOrEmpty(password)) {
            return null;
        }


        // Create BasicUser instance using Builder
        return new BasicUser.Builder()
                .setFirstName(firstName)
                .setLastName(lastName)
                .setDateOfBirth(Helper.getDateOfBirth(idNumber))
                .setEmail(email)
                .setIdNumber(idNumber)
                .setUsername(username)
                .setPhoneNumber(phoneNumber)
                .setPassword(password)
                .setUserType(userType)
                .build();
    }
}
