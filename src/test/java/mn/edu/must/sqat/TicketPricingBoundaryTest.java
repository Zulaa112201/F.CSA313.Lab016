package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/** Спецификациас гаргасан EP/BVA тестүүд. ID нь test-design.md-ийн T1-T22 мөртэй таарна. */
class TicketPricingBoundaryTest {

    private final TicketPricing tp = new TicketPricing();

    @ParameterizedTest(name = "{0}: basePrice({1}) = {2}")
    @CsvSource({
        "T2, 0, 0",
        "T3, 5, 0",
        "T4, 6, 5000",
        "T5, 17, 5000",
        "T6, 18, 10000",
        "T7, 64, 10000",
        "T8, 65, 4000",
        "T9, 120, 4000"
    })
    void basePriceAtBoundaries(String id, int age, int expected) {
        assertEquals(expected, tp.basePrice(age), id);
    }

    @ParameterizedTest(name = "{0}: basePrice({1}) throws")
    @CsvSource({
        "T1, -1",
        "T10, 121"
    })
    void basePriceRejectsInvalidAge(String id, int age) {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(age), id);
    }

    @ParameterizedTest(name = "{0}: finalPrice({1}, {2}, {3}) = {4}")
    @CsvSource({
        "T11, 30, false, 1, 10000",
        "T12, 30, false, 9, 10000",
        "T13, 30, false, 10, 8500",
        "T14, 30, true, 1, 12000",
        "T15, 30, true, 9, 12000",
        "T16, 30, true, 10, 10200",
        "T17, 12, true, 1, 6000",
        "T18, 70, true, 10, 4080",
        "T19, 3, true, 10, 0"
    })
    void finalPriceCombinesSurchargeAndDiscount(
            String id, int age, boolean weekend, int groupSize, int expected) {
        assertEquals(expected, tp.finalPrice(age, weekend, groupSize), id);
    }

    @ParameterizedTest(name = "{0}: finalPrice({1}, false, {2}) throws")
    @CsvSource({
        "T20, 30, 0",
        "T21, -1, 1",
        "T22, 121, 1"
    })
    void finalPriceRejectsInvalidInput(String id, int age, int groupSize) {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(age, false, groupSize), id);
    }
}
