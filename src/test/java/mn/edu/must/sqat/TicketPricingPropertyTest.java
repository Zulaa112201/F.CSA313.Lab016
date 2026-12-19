package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

/** finalPrice-ийн ерөнхий шинжүүдийг санамсаргүй оролтоор шалгана (seed тогтмол тул давтагдана). */
class TicketPricingPropertyTest {

    private static final int RUNS = 1000;
    private static final long SEED = 16L;

    private final TicketPricing tp = new TicketPricing();
    private final Random random = new Random(SEED);

    @Test
    void priceIsNeverNegative() {
        for (int i = 0; i < RUNS; i++) {
            int age = randomAge();
            boolean weekend = random.nextBoolean();
            int groupSize = 1 + random.nextInt(50);
            assertTrue(tp.finalPrice(age, weekend, groupSize) >= 0,
                    "age=" + age + " weekend=" + weekend + " groupSize=" + groupSize);
        }
    }

    @Test
    void groupDiscountIsExactlyFifteenPercent() {
        for (int i = 0; i < RUNS; i++) {
            int age = randomAge();
            boolean weekend = random.nextBoolean();
            int small = tp.finalPrice(age, weekend, 1 + random.nextInt(9));
            int large = tp.finalPrice(age, weekend, 10 + random.nextInt(50));
            assertEquals(small * 85 / 100, large, "age=" + age + " weekend=" + weekend);
        }
    }

    @Test
    void weekendSurchargeIsExactlyTwentyPercent() {
        for (int i = 0; i < RUNS; i++) {
            int age = randomAge();
            int groupSize = 1 + random.nextInt(9);
            int weekday = tp.finalPrice(age, false, groupSize);
            int weekend = tp.finalPrice(age, true, groupSize);
            assertEquals(weekday * 120 / 100, weekend, "age=" + age + " groupSize=" + groupSize);
        }
    }

    private int randomAge() {
        return random.nextInt(121);
    }
}
