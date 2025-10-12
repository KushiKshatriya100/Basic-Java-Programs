import java.util.Scanner;

class Matrix {
    int[][] mat;

    // Default constructor
    public Matrix() {
        mat = new int[2][2];
    }

    // Constructor with rows (jagged array allowed)
    public Matrix(int row) {
        mat = new int[row][];
    }

    // Constructor with rows and cols
    public Matrix(int row, int col) {
        mat = new int[row][col];
    }

    // Method to read matrix from user
    public void read(Scanner sc) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                System.out.print("Matrix[" + i + "][" + j + "] => ");
                mat[i][j] = sc.nextInt();
            }
        }
        System.out.println();
    }

    // Method to display matrix
    public void display() {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    // Matrix Addition
    public Matrix addMatrix(Matrix m2) {
        if (mat.length != m2.mat.length || mat[0].length != m2.mat[0].length) {
            System.out.println("Addition not possible! Dimension mismatch.");
            return null;
        }

        Matrix res = new Matrix(mat.length, mat[0].length);

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                res.mat[i][j] = mat[i][j] + m2.mat[i][j];
            }
        }
        return res;
    }

    // Matrix Subtraction
    public Matrix subMatrix(Matrix m) {
        if (mat.length != m2.mat.length || mat[0].length != m.mat[0].length) {
            System.out.println("Subtraction not possible! Dimension mismatch.");
            return null;
        }

        Matrix res = new Matrix(mat.length, mat[0].length);

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                res.mat[i][j] = mat[i][j] - m.mat[i][j];
            }
        }
        return res;
    }

    // Matrix Multiplication
    public Matrix mulMatrix(Matrix m) {
        if (mat[0].length != m.mat.length) {
            System.out.println("Multiplication not possible! Dimension mismatch.");
            return null;
        }

        Matrix res = new Matrix(mat.length, m.mat[0].length);

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < m.mat[0].length; j++) {
                for (int k = 0; k < mat[0].length; k++) {
                    res.mat[i][j] += mat[i][k] * m.mat[k][j];
                }
            }
        }
        return res;
    }

    // Cofactor of an element
    public Matrix findCofact(int row, int col) {
        int n = mat.length;
        if (n != mat[0].length) {
            System.out.println("Cofactor is defined only for square matrices!");
            return null;
        }

        Matrix cofact = new Matrix(n - 1, n - 1);

        int ci = 0;
        for (int i = 0; i < n; i++) {
            if (i == row) continue;
            int cj = 0;
            for (int j = 0; j < n; j++) {
                if (j == col) continue;
                cofact.mat[ci][cj] = mat[i][j];
                cj++;
            }
            ci++;
        }
        return cofact;
    }

    // Determinant of matrix
    public int determinant() {
        int n = mat.length;
        if (n == 1)
            return mat[0][0];
        if (n == 2)
            return (mat[0][0] * mat[1][1]) - (mat[0][1] * mat[1][0]);

        int det = 0;
        for (int j = 0; j < n; j++) {
            Matrix cofact = findCofact(0, j);
            det += Math.pow(-1, j) * mat[0][j] * cofact.determinant();
        }
        return det;
    }

    // Adjoint of matrix
    public Matrix adjoint() {
        int n = mat.length;
        Matrix adj = new Matrix(n, n);

        if (n == 1) {
            adj.mat[0][0] = 1;
            return adj;
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                Matrix cofact = findCofact(i, j);
                int sign = ((i + j) % 2 == 0) ? 1 : -1;
                adj.mat[j][i] = sign * cofact.determinant(); // transpose while storing
            }
        }
        return adj;
    }

    // Inverse of matrix
    public double[][] inverse() {
        int n = mat.length;
        int det = determinant();
        if (det == 0) {
            System.out.println("Inverse not possible (Determinant is 0).");
            return null;
        }

        Matrix adj = adjoint();
        double[][] inv = new double[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                inv[i][j] = (double) adj.mat[i][j] / det;
            }
        }
        return inv;
    }


}



public class CofactorDemo {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and cols of matrix: ");
        int r = sc.nextInt();
        int c = sc.nextInt();

        // First Matrix
        System.out.println("\nEnter elements for Matrix 1:");
        Matrix m1 = new Matrix(r, c);
        m1.read(sc);

        // Second Matrix
        System.out.println("\nEnter elements for Matrix 2:");
        Matrix m2 = new Matrix(r, c);
        m2.read(sc);

        System.out.println("Matrix 1:");
        m1.display();

        System.out.println("Matrix 2:");
        m2.display();

        // Addition
        Matrix add = m1.addMatrix(m2);
        if (add != null) {
            System.out.println("Addition Result:");
            add.display();
        }

        // Subtraction
        Matrix sub = m1.subMatrix(m2);
        if (sub != null) {
            System.out.println("Subtraction Result:");
            sub.display();
        }

        // Multiplication (only if possible)
        Matrix mul = m1.mulMatrix(m2);
        if (mul != null) {
            System.out.println("Multiplication Result:");
            mul.display();
        }

        // Multiplication (only if possible)
        Matrix cofatorMatrix = m1.findCofact(1,2);
        if (cofatorMatrix != null) {
            System.out.println("Cofactor Result:");
            cofatorMatrix.display();
        }


        int det = m1.determinant();
        System.out.println("Determinant = " + det);

        double[][] inv = m1.inverse();
        if (inv != null) {
            System.out.println("Inverse Matrix:");
            for (int i = 0; i < inv.length; i++) {
                for (int j = 0; j < inv[0].length; j++) {
                    System.out.printf("%.2f ", inv[i][j]);
                }
                System.out.println();
            }
        }




        sc.close();
    }
}
