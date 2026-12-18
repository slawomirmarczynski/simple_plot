package example.plot.axes;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BinSizeTest {

    @Test
    void constructorTest() {

        assertDoesNotThrow(() -> new BinSize(1.0, 2.0, 10));

        assertThrows(IllegalArgumentException.class, () -> new BinSize(Double.NaN, 1.0, 10));
        assertThrows(IllegalArgumentException.class, () -> new BinSize(1.0, Double.NaN, 10));
        assertThrows(IllegalArgumentException.class, () -> new BinSize(Double.POSITIVE_INFINITY, 1.0, 10));
        assertThrows(IllegalArgumentException.class, () -> new BinSize(Double.NEGATIVE_INFINITY, 1.0, 10));
        assertThrows(IllegalArgumentException.class, () -> new BinSize(1.0, Double.POSITIVE_INFINITY, 10));
        assertThrows(IllegalArgumentException.class, () -> new BinSize(1.0, Double.NEGATIVE_INFINITY, 10));
        assertThrows(IllegalArgumentException.class, () -> new BinSize(1.0, 1.0, 10));
        assertThrows(IllegalArgumentException.class, () -> new BinSize(2.0, 1.0, 10));
        assertThrows(IllegalArgumentException.class, () -> new BinSize(1.0, 2.0, 0));
        assertThrows(IllegalArgumentException.class, () -> new BinSize(1.0, 2.0, -5));
    }

    @Test
    void getMajorTicsStep() {
        fail("Not yet implemented");
    }

    @Test
    void getNumberOfMinorTics() {
        fail("Not yet implemented");
    }

    @Test
    void getLowTest() {
        BinSize result = null;

        result = new BinSize(1.0, 2.0, 10);
        assertEquals(1.0, result.getLow(), 1e-10);

        result = new BinSize(1.02, 2.0, 6);
        assertEquals(1.0, result.getLow(), 1e-10);
    }

    @Test
    void getHigh() {
        BinSize result = null;
        result = new BinSize(1.0, 2.0, 10);
        assertEquals(2.0, result.getHigh(), 1e-10);
    }
}