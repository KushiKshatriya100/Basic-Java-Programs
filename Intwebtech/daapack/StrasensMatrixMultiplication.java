package daapack;
// public class StrasensMatrixMultiplication{
//     public int[][] add(int a[][] , int b[][]){
//         int n= a.length;
//         int[][] result= new int[n][n];
//         for(int i=0; i<n; i++){
//             for(int j=0; j<n; j++){
//                 result[i][j]=a[i][j]+b[i][j];
//             }
//         }
//         return result;
//     }
//     public int[][] subtract(int a[][] , int b[][]){
//         int n= a.length;
//         int[][] result= new int[n][n];
//         for(int i=0; i<n; i++){
//             for(int j=0; j<n; j++){
//                 result[i][j]=a[i][j]-b[i][j];
//             }
//         }
//         return result;
//     }

//     public int[][] strassen(int A[][] , int B[][] ,int n){
        
//         if(n==1){
//             int[][] result = new int[1][1];
//             result[0][0] = A[0][0] * B[0][0];
//             return result;
//         }
//         else{
//             int half = n/2;

//             //Divide the Matrices A and B into Submatrices
//             int[][] A11 =  new int[half][half];
//             int[][] A12 =  new int[half][half];
//             int[][] A21 =  new int[half][half];
//             int[][] A22 =  new int[half][half];

//             int[][] B11 =  new int[half][half];
//             int[][] B12 =  new int[half][half];
//             int[][] B21 =  new int[half][half];
//             int[][] B22 =  new int[half][half];

//             //Fill Submatrices
//             for(int i=0; i<half; i++){
//                 for(int j=0; j<half; j++){
//                     A11[i][j] = A[i][j];
//                     A12[i][j] = A[i][j+half];
//                     A21[i][j] = A[i+half][j];
//                     A22[i][j] = A[i+half][j+half];

//                     B11[i][j] = B[i][j];
//                     B12[i][j] = B[i][j+half];
//                     B21[i][j] = B[i+half][j];
//                     B22[i][j] = B[i+half][j+half];
//                 }
//             }

//             int[][] P1 = strassen(A11,subtract(B12,B22),half);
//             int[][] P2 = strassen(add(A11,A12),B22,half);
//             int[][] P3 = strassen(add(A21, A22),B11,half);
//             int[][] P4 = strassen(A22, subtract(B21,B11),half);
//             int[][] P5 = strassen(add(A11,A22),add(B21,B22),half);
//             int[][] P6 = strassen(add(A11,A22),add(B11,B22),half);
//             int[][] P7 = strassen(subtract(A12,A22),add(B21,B22),half);
            
        
//             //Compute the submatrices of the result matrix C
//             int[][] C11 = add(subtract(add(P5,P4),P2),P6);
//             int[][] C12 = add(P1,P2);
//             int[][] C21 = add(P3,P4);
//             int[][] C22 = subtract(subtract(add(P5,P1),P3),P7);

//             //Combine the Submatrices into the result matrix C
//             int[][] C = new int[n][n];
//             for(int i=0; i<half; i++){
//                 for(int j=0; j<half; j++){
//                     C[i][j] = C11[i][j];
//                     C[i][j+half] = C12[i][j];
//                     C[i+half][j] = C21[i][j];
//                     C[i+half][j+half] = C22[i][j];
//                 }
//             }
//             return C;
        
//         }   
        
//     }

//     public void printMatrix(int[][] matrix) {
//         for (int i = 0; i < matrix.length; i++) {
//             for (int j = 0; j < matrix.length; j++) {
//                 System.out.print(matrix[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }


//     public static void main(String args[]){
//         StrasensMatrixMultiplication s1 = new StrasensMatrixMultiplication();
//         int mat1[][]={{5,3,0,2},{4,3,2,6},{7,8,1,4},{9,4,6,7}};
//         int mat2[][]={{3,2,4,7},{2,5,2,9},{3,9,0,2},{7,6,2,1}};
//         int MatMult[][]=new int[mat1.length][mat1.length];
        

//         MatMult = s1.strassen(mat1 , mat2 ,mat1.length);

//         System.out.println("Result of Matrix Multiplication using Strassen's Algorithm : ");
//         s1.printMatrix(MatMult);
//     }
// }

public class StrasensMatrixMultiplication {

    // Matrix addition
    public int[][] add(int a[][] , int b[][]){
        int n = a.length;
        int[][] result = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                result[i][j] = a[i][j] + b[i][j];
            }
        }
        return result;
    }

    // Matrix subtraction
    public int[][] subtract(int a[][] , int b[][]){
        int n = a.length;
        int[][] result = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                result[i][j] = a[i][j] - b[i][j];
            }
        }
        return result;
    }

    // Strassen's matrix multiplication
    public int[][] strassen(int A[][] , int B[][] , int n){
        if (n == 1) {
            int[][] result = new int[1][1];
            result[0][0] = A[0][0] * B[0][0];
            return result;
        } else {
            int half = n / 2;

            // Divide the Matrices A and B into Submatrices
            int[][] A11 = new int[half][half];
            int[][] A12 = new int[half][half];
            int[][] A21 = new int[half][half];
            int[][] A22 = new int[half][half];

            int[][] B11 = new int[half][half];
            int[][] B12 = new int[half][half];
            int[][] B21 = new int[half][half];
            int[][] B22 = new int[half][half];

            // Fill Submatrices
            for (int i = 0; i < half; i++) {
                for (int j = 0; j < half; j++) {
                    A11[i][j] = A[i][j];
                    A12[i][j] = A[i][j + half];
                    A21[i][j] = A[i + half][j];
                    A22[i][j] = A[i + half][j + half];

                    B11[i][j] = B[i][j];
                    B12[i][j] = B[i][j + half];
                    B21[i][j] = B[i + half][j];
                    B22[i][j] = B[i + half][j + half];
                }
            }

            // Compute the 7 products using Strassen's formulas
            int[][] P1 = strassen(A11, subtract(B12, B22), half);
            int[][] P2 = strassen(add(A11, A12), B22, half);
            int[][] P3 = strassen(add(A21, A22), B11, half);
            int[][] P4 = strassen(A22, subtract(B21, B11), half);
            int[][] P5 = strassen(add(A11, A22), add(B21, B22), half);
            int[][] P6 = strassen(add(A11, A22), add(B11, B22), half);  // Correct P6
            int[][] P7 = strassen(subtract(A12, A22), add(B21, B22), half);  // Correct P7

            // Compute the submatrices of the result matrix C
            int[][] C11 = add(subtract(add(P5, P4), P2), P6);
            int[][] C12 = add(P1, P2);
            int[][] C21 = add(P3, P4);
            int[][] C22 = subtract(subtract(add(P5, P1), P3), P7);

            // Combine the submatrices into the result matrix C
            int[][] C = new int[n][n];
            for (int i = 0; i < half; i++) {
                for (int j = 0; j < half; j++) {
                    C[i][j] = C11[i][j];
                    C[i][j + half] = C12[i][j];
                    C[i + half][j] = C21[i][j];
                    C[i + half][j + half] = C22[i][j];
                }
            }
            return C;
        }
    }

    // Print matrix function for clearer display
    public void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String args[]) {
        StrasensMatrixMultiplication s1 = new StrasensMatrixMultiplication();

        int mat1[][] = {{5, 3, 0, 2}, {4, 3, 2, 6}, {7, 8, 1, 4}, {9, 4, 6, 7}};
        int mat2[][] = {{3, 2, 4, 7}, {2, 5, 2, 9}, {3, 9, 0, 2}, {7, 6, 2, 1}};
        int MatMult[][] = new int[mat1.length][mat1.length];
        MatMult = s1.strassen(mat1, mat2, mat1.length);

        // Print the resulting matrix after multiplication
        System.out.println("Result of Matrix Multiplication using Strassen's Algorithm:");
        s1.printMatrix(MatMult);
    }
}

