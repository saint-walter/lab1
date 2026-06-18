package lab1;

public final class Lab1 {

    private Lab1() {
    }

    public static void main(String[] args) {

        float[][] aValues = {
                {1.5f, 2.0f, 0.5f},
                {3.0f, -1.0f, 4.2f},
                {0.0f, 5.5f, -2.5f},
                {2.2f, 1.1f, 3.3f}
        };

        float[][] bValues = {
                {2.0f, 1.0f, 0.0f, 4.0f},
                {0.5f, 3.0f, -1.0f, 1.0f},
                {1.0f, -2.0f, 2.5f, 0.0f}
        };

        try {
            Matrix matrixA = new Matrix(aValues);
            Matrix matrixB = new Matrix(bValues);
            Matrix matrixC = matrixA.multiply(matrixB);
            System.out.println("Матриця A:");
            System.out.println(matrixA);
            System.out.println("Матриця B:");
            System.out.println(matrixB);
            System.out.println("Результуюча матриця C = A x B:");
            System.out.println(matrixC);
            float analysisResult = MatrixAnalyzer.sumOddMaxEvenMin(matrixC);
            System.out.println("Сума найбільших елементів у непарних рядках "
                    + "та найменших елементів у парних рядках матриці C: "
                    + analysisResult);

        } catch (MatrixDimensionException e) {
            System.err.println("Помилка розмірності матриці: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Некоректні дані матриці: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Неочікувана помилка: " + e.getMessage());
        }
    }
}
