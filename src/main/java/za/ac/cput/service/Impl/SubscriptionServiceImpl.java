package za.ac.cput.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.domain.*;
import za.ac.cput.repository.BusinessUserRepository;
import za.ac.cput.repository.ProUserRepository;
import za.ac.cput.repository.SubscriptionRepository;
import za.ac.cput.service.ISubscriptionService;

import java.time.LocalDate;
import java.util.List;

@Service
public class SubscriptionServiceImpl implements ISubscriptionService {

    private final SubscriptionRepository repository;
    private final ProUserRepository proUserRepository;
    private final BusinessUserRepository businessUserRepository;

    @Autowired
    public SubscriptionServiceImpl(SubscriptionRepository repository,ProUserRepository proUserRepository, BusinessUserRepository businessUserRepository) {
        this.repository = repository;
        this.proUserRepository = proUserRepository;
        this.businessUserRepository = businessUserRepository;
    }

    @Override
    public Subscription create(Subscription subscription) {
        return repository.save(subscription);
    }

    @Override
    public Subscription read(Long subscriptionId) {
        return repository.findById(subscriptionId).orElse(null);
    }

    @Override
    public Subscription update(Subscription subscription) {
        return repository.save(subscription);
    }

    @Override
    public List<Subscription> getAll() {
        return repository.findAll();
    }

    @Override
    public void delete(Long subscriptionId) {
        repository.deleteById(subscriptionId);
    }


    public boolean isActive(Long subscriptionId) {
        Subscription subscription = read(subscriptionId);
        return subscription != null
                && subscription.getStatus() == SubscriptionStatus.ACTIVE
                && subscription.getNextDueDate().isAfter(LocalDate.now());
    }
    @Override
    public Subscription createProSubscription(Long proUserId) {
        ProUser proUser = proUserRepository.findById(proUserId);
        if (proUser == null) {
            throw new IllegalArgumentException("ProUser not found with ID: " + proUserId);
        }

        // Logic to check for existing active subscription (optional but recommended)

        // 1. Define Dates (30 days/1 month later)
        LocalDate paymentDate = LocalDate.now();
        LocalDate nextDueDate = paymentDate.plusMonths(1);

        // 2. Build the new Subscription
        Subscription newSubscription = new Subscription.Builder()
                .setProUser(proUser)
                .setPaymentDate(paymentDate)
                .setNextDueDate(nextDueDate)
                .setStatus(SubscriptionStatus.ACTIVE)
                .build();

        // 3. Save and return
        return subscriptionRepository.save(newSubscription); // Assuming you have a JpaRepository
    }

    @Override
    public Subscription createBusinessSubscription(Long businessUserId) {
        BusinessUser businessUser = businessUserRepository.findById(businessUserId);
        if (businessUser == null) {
            throw new IllegalArgumentException("BusinessUser not found with ID: " + businessUserId);
        }

        // 1. Define Dates (30 days/1 month later)
        LocalDate paymentDate = LocalDate.now();
        LocalDate nextDueDate = paymentDate.plusMonths(1);

        // 2. Build the new Subscription
        Subscription newSubscription = new Subscription.Builder()
                .setBusinessUser(businessUser)
                .setPaymentDate(paymentDate)
                .setNextDueDate(nextDueDate)
                .setStatus(SubscriptionStatus.ACTIVE)
                .build();

        // 3. Save and return
        return subscriptionRepository.save(newSubscription);
    }

}
