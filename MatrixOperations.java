public class MatrixOperations {
    public static void main(String[] args) {
        int[][] A = {{1, 2}, {3, 4}};
        int[][] B = {{5, 6}, {7, 8}};

        int[][] add = new int[2][2];
        int[][] sub = new int[2][2];
        int[][] mul = new int[2][2];
        int[][] trans = new int[2][2];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                add[i][j] = A[i][j] + B[i][j];
                sub[i][j] = A[i][j] - B[i][j];
                trans[i][j] = A[j][i];
            }
        }

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                mul[i][j] = 0;
                for (int k = 0; k < 2; k++) {
                    mul[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        int detA = A[0][0] * A[1][1] - A[0][1] * A[1][0];

        System.out.println("Addition:");
        System.out.println(add[0][0] + " " + add[0][1]);
        System.out.println(add[1][0] + " " + add[1][1]);

        System.out.println("Subtraction:");
        System.out.println(sub[0][0] + " " + sub[0][1]);
        System.out.println(sub[1][0] + " " + sub[1][1]);

        System.out.println("Multiplication:");
        System.out.println(mul[0][0] + " " + mul[0][1]);
        System.out.println(mul[1][0] + " " + mul[1][1]);

        System.out.println("Transpose of A:");
        System.out.println(trans[0][0] + " " + trans[0][1]);
        System.out.println(trans[1][0] + " " + trans[1][1]);

        System.out.println("Determinant of A: " + detA);
    }
}

// Output:
// Addition:
// 6 8
// 10 12
// Subtraction:
// -4 -4
// -4 -4
// Multiplication:
// 19 22
// 43 50
// Transpose of A:
// 1 3
// 2 4
// Determinant of A: -2
