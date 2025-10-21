package za.ac.cput.factory;

import za.ac.cput.domain.*;
import java.time.LocalDate;

public class SubscriptionFactory {


    // Method to create a Subscription for a ProUser
    public static Subscription createProUserSubscription(ProUser proUser, LocalDate paymentDate, LocalDate nextDueDate, SubscriptionStatus status) {
        if (proUser == null || paymentDate == null || nextDueDate == null || status == null) {
            return null;  // Return null if any required field is missing
        }

        return new Subscription.Builder()
                .setPaymentDate(paymentDate)
                .setNextDueDate(nextDueDate)
                .setStatus(status)
                .setProUser(proUser) // Associate the subscription with the ProUser
                .build();
    }

    // Method to create a Subscription for a BusinessUser
    public static Subscription createBusinessUserSubscription(BusinessUser businessUser, LocalDate paymentDate, LocalDate nextDueDate, SubscriptionStatus status) {
        if (businessUser == null || paymentDate == null || nextDueDate == null || status == null) {
            return null;  // Return null if any required field is missing
        }

        return new Subscription.Builder()
                .setPaymentDate(paymentDate)
                .setNextDueDate(nextDueDate)
                .setStatus(status)
                .setBusinessUser(businessUser) // Associate the subscription with the BusinessUser
                .build();
    }
}
