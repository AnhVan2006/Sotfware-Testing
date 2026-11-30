
package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NumberAnalyzerTest {

    @Test
    public void testPath1() {
        assertEquals("So chan: 3, So le: 0",
                NumberAnalyzer.analyze(new int[]{2, 4, 6}));
    }

    @Test
    public void testPath2() {
        assertEquals("So chan: 2, So le: 1",
                NumberAnalyzer.analyze(new int[]{2, 4, 5}));
    }

    @Test
    public void testPath3() {
        assertEquals("So chan: 2, So le: 1",
                NumberAnalyzer.analyze(new int[]{2, 3, 6}));
    }

    @Test
    public void testPath4() {
        assertEquals("So chan: 1, So le: 2",
                NumberAnalyzer.analyze(new int[]{2, 3, 5}));
    }

    @Test
    public void testPath5() {
        assertEquals("So chan: 2, So le: 1",
                NumberAnalyzer.analyze(new int[]{1, 4, 6}));
    }

    @Test
    public void testPath6() {
        assertEquals("So chan: 1, So le: 2",
                NumberAnalyzer.analyze(new int[]{1, 4, 5}));
    }

    @Test
    public void testPath7() {
        assertEquals("So chan: 1, So le: 2",
                NumberAnalyzer.analyze(new int[]{1, 3, 6}));
    }

    @Test
    public void testPath8() {
        assertEquals("So chan: 0, So le: 3",
                NumberAnalyzer.analyze(new int[]{1, 3, 5}));
    }
}
