public class MatrixDemo1 {
    public static void main(String args[]){
        System.out.println("Diagonal should be non zero and non diagonal should be zero Then true otherwise false");

        int Mat[][] = {{1,0,0,3},{0,4,9,0},{0,3,6,0},{2,0,0,8}};
        for(int i=0; i<Mat.length; i++){
            for(int j=0; j<Mat[0].length; j++){
                System.out.print(Mat[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Pattern is : " + matPattern(Mat));
    }
    private static boolean matPattern(int mat[][]){
        for(int i=0; i<mat.length; i++){
            for(int j=0; j<mat[0].length; j++){
                if((i==j && mat[i][j]==0) || ((i+j)==mat.length-1 && mat[i][j]==0)){
                    return false;
                }
                else if(mat[i][j] != 0 && i!=j && (i+j)!=mat[0].length-1){
                    return false;
                }
            }
        }
        return true;
    }
}
