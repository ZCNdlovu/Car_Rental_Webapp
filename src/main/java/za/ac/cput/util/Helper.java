package za.ac.cput.util;


import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.google.i18n.phonenumbers.NumberParseException;
import com.google.i18n.phonenumbers.Phonenumber;
import org.apache.commons.validator.routines.EmailValidator;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.*;
import java.time.DateTimeException;
import java.time.LocalDate;

public class Helper {


    private static final PhoneNumberUtil phoneUtil = PhoneNumberUtil.getInstance();

    // -----------------------------
    // Generic validations
    // -----------------------------
    public static boolean isNullOrEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    public static boolean isPositive(BigDecimal value) {
        return value != null && value.compareTo(BigDecimal.ZERO) > 0;
    }

    public static boolean isPositiveNumber(Number value) {
        return value != null && value.doubleValue() > 0;
    }

    // -----------------------------
    // Phone validation
    // -----------------------------
    public static boolean isValidPhoneNumber(String phoneNumber, String regionCode) {
        try {
            Phonenumber.PhoneNumber number = phoneUtil.parse(phoneNumber, regionCode);
            return phoneUtil.isValidNumber(number);
        } catch (NumberParseException e) {
            return false;
        }
    }

    // -----------------------------
    // Email validation
    // -----------------------------
    public static boolean isValidEmail(String email) {
        return !isNullOrEmpty(email) && EmailValidator.getInstance().isValid(email);
    }

    // -----------------------------
    // ID validation (for Date of Birth extraction)
    // -----------------------------
    public static LocalDate getDateOfBirth(String id) {
        if (isNullOrEmpty(id) || id.length() < 6) return null;

        try {
            int year = Integer.parseInt(id.substring(0, 2));
            int month = Integer.parseInt(id.substring(2, 4));
            int day = Integer.parseInt(id.substring(4, 6));

            // Assume year is in the range 1900-1999 if >= 50, else 2000-2099
            year += (year >= 50) ? 1900 : 2000;

            return LocalDate.of(year, month, day);
        } catch (NumberFormatException | DateTimeException e) {
            System.out.println("Invalid ID Number format: " + e.getMessage());
            return null;
        }
    }

    // -----------------------------
    // Banking details validation
    // -----------------------------
    public static boolean isValidAccountNumber(String accountNumber) {
        return !isNullOrEmpty(accountNumber) && accountNumber.matches("[0-9A-Za-z]{6,20}");
    }

    public static boolean isValidBankName(String bankName) {
        return !isNullOrEmpty(bankName) && bankName.length() >= 3;
    }

    // -----------------------------
    // Booking validations
    // -----------------------------
    public static boolean isValidBookingDates(LocalDate startDate, LocalDate endDate) {
        return startDate != null && endDate != null && endDate.isAfter(startDate);
    }

    // -----------------------------
    // Car validations
    // -----------------------------
    public static boolean isValidCarBrand(String brand) {
        return !isNullOrEmpty(brand) && brand.length() >= 2;
    }

    public static boolean isValidCarModel(String model) {
        return !isNullOrEmpty(model) && model.length() >= 1;
    }

    public static boolean isValidPricePerDay(BigDecimal price) {
        return isPositive(price);
    }
}
