package lab1;

import java.util.Arrays;

public class Matrix {

    private final float[][] data;
    private final int rows;
    private final int cols;

    public Matrix(float[][] data) {
        if (data == null || data.length == 0 || data[0].length == 0) {
            throw new IllegalArgumentException("Дані матриці не можуть бути порожніми.");
        }
        this.rows = data.length;
        this.cols = data[0].length;
        for (float[] row : data) {
            if (row.length != cols) {
                throw new IllegalArgumentException("Усі рядки матриці повинні мати однакову довжину.");
            }
        }
        this.data = data;
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public float get(int i, int j) {
        return data[i][j];
    }

    public Matrix multiply(Matrix other) throws MatrixDimensionException {
        if (other == null) {
            throw new MatrixDimensionException("Друга матриця дорівнює null.");
        }
        if (this.cols != other.rows) {
            throw new MatrixDimensionException(
                    "Неможливо помножити матриці: кількість стовпців A (" + this.cols
                            + ") має дорівнювати кількості рядків B (" + other.rows + ").");
        }

        float[][] result = new float[this.rows][other.cols];
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < other.cols; j++) {
                float sum = 0f;
                for (int k = 0; k < this.cols; k++) {
                    sum += this.data[i][k] * other.data[k][j];
                }
                result[i][j] = sum;
            }
        }
        return new Matrix(result);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (float[] row : data) {
            sb.append(Arrays.toString(row)).append(System.lineSeparator());
        }
        return sb.toString();
    }
}
