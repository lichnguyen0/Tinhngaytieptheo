import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class NextDayCalculatorTest {

    @Test
    public void testNextDay() {
        assertEquals("2/1/2018", NextDayCalculator.getNextDay(1, 1, 2018));
    }

    @Test
    public void testNextMonth() {
        assertEquals("1/2/2018", NextDayCalculator.getNextDay(31, 1, 2018));
    }

    @Test
    public void testNextMonth01() {
        assertEquals("1/5/2018", NextDayCalculator.getNextDay(30,  4,  2018));
    }
    @Test
    public void testNextMonth02 () {
        assertEquals("1/3/2018", NextDayCalculator.getNextDay(28,  2,  2018));
    }
    @Test
    public void testNextMonth03 () {
        assertEquals("1/3/2020", NextDayCalculator.getNextDay(29,2,2020));
    }

    @Test
    public void testNextYear () {
        assertEquals("1/1/2019", NextDayCalculator.getNextDay(31,12,2018));
    }
}
