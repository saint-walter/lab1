package lab1;

/**
 * Виконує аналітичну операцію над результуючою матрицею C відповідно
 * до варіанту C11 = 5: сума найбільших елементів у рядках з непарними
 * номерами та найменших елементів у рядках з парними номерами
 * (нумерація рядків починається з 1).
 */
public final class MatrixAnalyzer {

    private MatrixAnalyzer() {
    }

    public static float sumOddMaxEvenMin(Matrix c) {
        float total = 0f;
        for (int i = 0; i < c.getRows(); i++) {
            int rowNumber = i + 1; // нумерація рядків з 1
            float extreme = c.get(i, 0);
            for (int j = 1; j < c.getCols(); j++) {
                float value = c.get(i, j);
                if (rowNumber % 2 != 0) {
                    if (value > extreme) {
                        extreme = value;
                    }
                } else {
                    if (value < extreme) {
                        extreme = value;
                    }
                }
            }
            total += extreme;
        }
        return total;
    }
}
