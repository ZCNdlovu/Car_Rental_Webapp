package za.ac.cput.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.domain.*;
import za.ac.cput.service.*;
import za.ac.cput.service.Impl.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/subscription")
@CrossOrigin(origins = "http://localhost:5173")
public class SubscriptionController {

    @Autowired private SubscriptionServiceImpl subscriptionService;
    @Autowired private ProUserServiceImpl proUserService;
    @Autowired private BusinessUserServiceImpl businessUserService;

    // === 1. Subscribe when signing up ===
    @PostMapping("/create/{userId}/{userType}")
    public ResponseEntity<?> createSubscription(
            @PathVariable Long userId,
            @PathVariable String userType) {
        try {
            // Step 1: Validate User Existence
            if (!("PRO".equals(userType) || "BUSINESS".equals(userType))) {
                return ResponseEntity.badRequest().body("Invalid user type.");
            }

            // Step 2: Delegate creation to the service layer
            Subscription subscription;

            if ("PRO".equals(userType)) {
                // Assuming subscriptionService.createProSubscription handles user fetching
                subscription = subscriptionService.createProSubscription(userId);
            } else { // BUSINESS
                subscription = subscriptionService.createBusinessSubscription(userId);
            }

            // Optional: You could return a DTO instead of the full entity
            return ResponseEntity.status(HttpStatus.CREATED).body(subscription);

        } catch (IllegalArgumentException e) {
            // Catch errors from service like "User not found" or "Already Active"
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error creating subscription: " + e.getMessage());
        }
    }
    @PostMapping("/renew/{subscriptionId}")
    public ResponseEntity<?> renewSubscription(@PathVariable Long subscriptionId,
                                               @RequestParam double amount) {
        // 1️⃣ Load existing subscription
        Subscription subscription = subscriptionService.read(subscriptionId);
        if (subscription == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Subscription not found with ID: " + subscriptionId);
        }

        // 2️⃣ Use builder to create a new updated subscription
        Subscription updatedSubscription = new Subscription.Builder()
                .copy(subscription) // copy existing fields
                .setPaymentDate(LocalDate.now()) // update payment date
                .setNextDueDate(LocalDate.now().plusMonths(1)) // next due date
                .setStatus(SubscriptionStatus.ACTIVE) // set to active
                .build();

        // 3️⃣ Save the updated subscription
        updatedSubscription = subscriptionService.update(updatedSubscription);

        // 4️⃣ Return updated subscription
        return ResponseEntity.ok(updatedSubscription);
    }

    // === 3. Check subscription status ===
    @GetMapping("/status/{subscriptionId}")
    public ResponseEntity<?> checkStatus(@PathVariable Long subscriptionId) {
        Subscription subscription = subscriptionService.read(subscriptionId);
        if (subscription == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Subscription not found with ID: " + subscriptionId);
        }

        boolean active = subscription.getPaymentDate().isAfter(LocalDate.now()) && subscription.isActive();
        return ResponseEntity.ok(active ? "Subscription is ACTIVE" : "Subscription has EXPIRED");
    }


    // === 4. Get all subscriptions ===
    @GetMapping("/all")
    public ResponseEntity<List<Subscription>> getAll() {
        return ResponseEntity.ok(subscriptionService.getAll());
    }

    // === 5. Delete subscription ===
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        subscriptionService.delete(id);
        return ResponseEntity.ok("Subscription deleted successfully.");
    }
}
