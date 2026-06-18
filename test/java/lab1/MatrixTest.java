package lab1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MatrixTest {

    @Test
    void multiplyProducesCorrectResult() throws MatrixDimensionException {
        Matrix a = new Matrix(new float[][]{{1f, 2f}, {3f, 4f}});
        Matrix b = new Matrix(new float[][]{{5f, 6f}, {7f, 8f}});

        Matrix c = a.multiply(b);

        assertEquals(19f, c.get(0, 0));
        assertEquals(22f, c.get(0, 1));
        assertEquals(43f, c.get(1, 0));
        assertEquals(50f, c.get(1, 1));
    }

    @Test
    void multiplyThrowsOnDimensionMismatch() {
        Matrix a = new Matrix(new float[][]{{1f, 2f, 3f}});
        Matrix b = new Matrix(new float[][]{{1f}, {2f}});

        assertThrows(MatrixDimensionException.class, () -> a.multiply(b));
    }

    @Test
    void constructorRejectsRaggedRows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Matrix(new float[][]{{1f, 2f}, {3f}}));
    }

    @Test
    void sumOddMaxEvenMinComputesExpectedValue() {
        Matrix c = new Matrix(new float[][]{
                {1f, 5f, 2f},  // рядок 1 (непарний) -> максимум = 5
                {4f, 1f, 3f},  // рядок 2 (парний) -> мінімум = 1
                {7f, 2f, 9f}   // рядок 3 (непарний) -> максимум = 9
        });

        float result = MatrixAnalyzer.sumOddMaxEvenMin(c);

        assertEquals(15f, result); // 5 + 1 + 9
    }
}
