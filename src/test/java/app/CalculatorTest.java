package app;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;
import org.junit.jupiter.api.Tag;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    @Test
    void testAll(){
        Calculator cl = new Calculator();
        int res01 = cl.price(10, 5);
        assertEquals(50, res01);
        boolean res02 = cl.canBuy(30, 10);
        assertEquals(true, res02);
        String res03 = cl.status(2);
        assertEquals("small", res03);
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 3, 10, 5, 0, 6})
    void testStats(int items){
        Calculator cl = new Calculator();
        String res04 = cl.status(items);
        assertNotNull(res04);
    }

    @ParameterizedTest
    @CsvSource({
            "10, 5, 50",
            "2, 3, 6",
            "0, 100, 0",
    })

    void testPrice(int items, int price, int expected){
        Calculator cl = new Calculator();
        int res05 = cl.price(items, price);
        assertEquals(expected, res05);
    }

    @TestFactory
    Stream<DynamicTest> dynamicTestStream(){
        Calculator cl = new Calculator();
        List<int[]> testData = List.of(
                new int[]{0},
                new int[]{3},
                new int[]{7}
        );
        return testData.stream().map(data -> DynamicTest.dynamicTest("status = " + data[0],
                () -> assertNotNull(cl.status(data[0]))
                )
        );
    }
    @Tag("status")
    @Test
    void testCanBuy(){
        Calculator cl = new Calculator();
        int balance = 50;
        Assumptions.assumeTrue(balance > 0, "Good");
        boolean res06 = cl.canBuy(balance, 30);
        assertTrue(res06);
    }

    @Tag("price")
    @Test
    void testPrices(){
        Calculator cl = new Calculator();
        int res07 = cl.price(20, 1);
        assertEquals(20, res07);
    }

    @Tag("price")
    @ParameterizedTest
    @CsvSource({
            "2, 5, 10",
            "5, 5, 25",
            "2, 2, 4"
    })
    void testPriceP(int items, int price, int expected){
        Calculator cl = new Calculator();
        int res08 = cl.price(items, price);
        assertEquals(expected, res08);
    }

    @Tag("status")
    @ParameterizedTest
    @ValueSource(ints = {1, 3, 10})
    void testStatusNE(int items){
        Calculator cl = new Calculator();
        String res09 = cl.status(items);
        assertNotNull(res09);
    }

    @Tag("status")
    @TestFactory
    Stream<DynamicTest> dynamicTest(){
        Calculator cl = new Calculator();
        List<int[]> testData = List.of(
                new int[]{0},
                new int[]{3},
                new int[]{7}
        );
        return testData.stream().map(data ->
        DynamicTest.dynamicTest(
                "status = " + data[0],
                () -> assertNotNull(cl.status(data[0]))
        ));
    }

    @Tag("price")
    @Test
    void testCanBuyPos(){
        Calculator cl = new Calculator();
        int balance = 50;
        Assumptions.assumeTrue(balance > 0, "good");
        boolean res10 = cl.canBuy(balance, 30);
        assertTrue(res10);
    }
}

