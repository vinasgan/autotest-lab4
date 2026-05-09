import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class PointPositionDeterminerTest {

    private PointPositionDeterminer determiner;

    @BeforeEach
    void setUp() {
        determiner = new PointPositionDeterminer();
    }

    @ParameterizedTest
    @CsvSource({
            "0, 0, inside",
            "3, 4, corner",
            "-3, -4, corner",
            "3, 0, vertical border",
            "-3, 2, vertical border",
            "0, 4, horizontal border",
            "-1, -4, horizontal border",
            "-4, 0, outside",
            "8, 0, outside",
            "0, -5, outside",
            "0, 7, outside",
            "a, 1, not numbers coordinates",
            "null, abc, not numbers coordinates",
            "5.2, 4.5, not integers coordinates",
            "2147483647, 0, outside",
            "-2147483648, 0, outside",
    })

    void testDeterminePointPosition(String x, String y, String expected) {
        String result = determiner.determinePointPosition(x, y);
        assertEquals(expected, result, "Failed for coordinates: (" + x + ", " + y + ")");
    }
}