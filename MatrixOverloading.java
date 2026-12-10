public class MatrixOverloading {

    // Same name - 2 Matrix Addition
    void calculate(int[][] A, int[][] B) {
        System.out.println("Addition:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print((A[i][j] + B[i][j]) + " ");
            }
            System.out.println();
        }
    }

    // Same name - 1 Matrix Transpose
    void calculate(int[][] A) {
        System.out.println("Transpose:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(A[j][i] + " ");
            }
            System.out.println();
        }
    }

    // Same name - 1 Matrix + 1 Number
    void calculate(int[][] A, int num) {
        System.out.println("Matrix + " + num + ":");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print((A[i][j] + num) + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] A = {{1, 2}, {3, 4}};
        int[][] B = {{5, 6}, {7, 8}};

        MatrixOverloading m = new MatrixOverloading();
        m.calculate(A, B);
        m.calculate(A);
        m.calculate(A, 10);
    }
}

// Output:
// Addition:
// 6 8
// 10 12
// Transpose:
// 1 3
// 2 4
// Matrix + 10:
// 11 12
// 13 14
