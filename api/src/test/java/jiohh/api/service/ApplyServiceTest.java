package jiohh.api.service;

import jiohh.api.repository.CouponRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@SpringBootTest
class ApplyServiceTest {
    @Autowired
    private ApplyService applyService;

    @Autowired
    private CouponRepository couponRepository;

    @Test
    public void 한번만응모(){
        applyService.apply(1L);

        long count = couponRepository.count();

        Assertions.assertThat(count).isEqualTo( 1);
    }

    @Test
    public void 여러명응모() throws InterruptedException {
        int threadCount = 1000;
        ExecutorService executorService = Executors.newFixedThreadPool(threadCount);
        CountDownLatch latch = new CountDownLatch(threadCount);

        for(int i = 0; i < threadCount; i++){
            long userId = i;
            executorService.submit(()->{
                try{
                    applyService.apply(userId);
                }finally {
                    latch.countDown();
                }
            });
        }

        latch.await();


        /*
        테스트 케이스가 실패하는 이유
        Producer가 데이터를 전송한 이후에 Consumer가 데이터를 처리하는 시간이 있으므로
        이때 테스트케이스가 종료되어 확인하게 되면 실패할 수 밖에 없음
        */
        Thread.sleep(10000);

        long count = couponRepository.count();

        Assertions.assertThat(count).isEqualTo(100);

    }

    @Test
    public void 한명당_한개의쿠폰만_발급() throws InterruptedException {
        int threadCount = 1000;
        ExecutorService executorService = Executors.newFixedThreadPool(threadCount);
        CountDownLatch latch = new CountDownLatch(threadCount);

        for(int i = 0; i < threadCount; i++){
            long userId = i;
            executorService.submit(()->{
                try{
                    applyService.apply(1L);
                }finally {
                    latch.countDown();
                }
            });
        }

        latch.await();

        Thread.sleep(10000);

        long count = couponRepository.count();

        Assertions.assertThat(count).isEqualTo(1L);

    }
}