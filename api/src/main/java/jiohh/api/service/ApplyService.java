package jiohh.api.service;

import jiohh.api.producer.CouponCreateProducer;
import jiohh.api.repository.AppliedUserRepository;
import jiohh.api.repository.CouponCountRepository;
import jiohh.api.repository.CouponRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ApplyService {

    private final CouponRepository couponRepository;

    private final CouponCountRepository couponCountRepository;

    private final CouponCreateProducer couponCreateProducer;

    private final AppliedUserRepository appliedUserRepository;

    public void apply(Long userId){
        Long apply = appliedUserRepository.add(userId);

        if(apply != 1){
            return;
        }

        long count = couponCountRepository.increment();

        if(count > 100){
            return;
        }

//        couponRepository.save(new Coupon(userId));
        couponCreateProducer.create(userId);
    }
}
