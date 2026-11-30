
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NumberAnalyzerTest {

    @Test
    public void testAllEven() {
        int[] numbers = {2, 4, 6};

        assertEquals(
                "So chan: 3, So le: 0",
                NumberAnalyzer.analyze(numbers)
        );
    }

    @Test
    public void testAllOdd() {
        int[] numbers = {1, 3, 5};

        assertEquals(
                "So chan: 0, So le: 3",
                NumberAnalyzer.analyze(numbers)
        );
    }
}
