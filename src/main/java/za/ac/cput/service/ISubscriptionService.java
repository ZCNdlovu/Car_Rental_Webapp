package za.ac.cput.service;

import za.ac.cput.domain.Subscription;
import java.util.List;
import java.util.Optional;

public interface ISubscriptionService extends IService<Subscription, Long> {
    Subscription createProSubscription(Long proUserId);
    Subscription createBusinessSubscription(Long businessUserId);
    void delete(Long subscriptionId);


}
