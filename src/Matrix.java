public class Matrix {
    // элементы матрицы
    private final double[][] data;
    // количество строк
    private final int rows;
    // количество столбцов
    private final int cols;

    // создание нулевой матрицы заданного размера
    public Matrix(int rows, int cols) {
        if (rows <= 0 || cols <= 0) {
            throw new IllegalArgumentException("Размеры должны быть положительными");
        }
        this.rows = rows;
        this.cols = cols;
        this.data = new double[rows][cols];
    }

    // создание матрицы из готового двумерного массива
    public Matrix(double[][] source) {
        this.rows = source.length;
        this.cols = source[0].length;
        this.data = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            // все строки должны быть одной длины
            if (source[i].length != cols) {
                throw new IllegalArgumentException("Строки разной длины");
            }
            // копируем строку, чтобы не зависеть от исходного массива
            System.arraycopy(source[i], 0, data[i], 0, cols);
        }
    }

    // сложение матриц одинакового размера
    public Matrix add(Matrix other) {
        if (rows != other.rows || cols != other.cols) {
            throw new IllegalArgumentException("Размеры матриц не совпадают");
        }
        Matrix result = new Matrix(rows, cols);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                // поэлементная сумма
                result.data[i][j] = data[i][j] + other.data[i][j];
            }
        }
        return result;
    }

    // умножение матриц, столбцы первой должны равняться строкам второй
    public Matrix multiply(Matrix other) {
        if (cols != other.rows) {
            throw new IllegalArgumentException("Умножение невозможно: несовместимые размеры");
        }
        Matrix result = new Matrix(rows, other.cols);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < other.cols; j++) {
                // сумма произведений строки i на столбец j
                double sum = 0;
                for (int k = 0; k < cols; k++) {
                    sum += data[i][k] * other.data[k][j];
                }
                result.data[i][j] = sum;
            }
        }
        return result;
    }

    // вывод матрицы в виде строк
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (double[] row : data) {
            for (double value : row) {
                sb.append(String.format("%8.2f", value));
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
