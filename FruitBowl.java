import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;
public class FruitBowl {
    static class DistanceData {
        int x1;
        int x2;
        int y1;
        int y2;
        int distance;
        public DistanceData(){}

        public DistanceData(int x1, int x2, int y1, int y2) {
            this.x1 = x1;
            this.x2 = x2;
            this.y1 = y1;
            this.y2 = y2;
            this.distance = twoPointDistance(x1, x2, y1, y2);
        }

        private static int twoPointDistance(int x1, int y1, int x2, int y2) {
        return (int) Math.floor(Math.sqrt((x2 - x1)*(x2 - x1) + (y2 - y1)*(y2 - y1)));
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of points");
        int perimeter =0;
        int numOfPoints = sc.nextInt();
        System.out.println();

        int [][] pointMat = new int[numOfPoints][2];
        for(int i=0; i<numOfPoints; i++){
            System.out.print("Enter pair of x and y : \n");
            for(int j=0; j<pointMat[0].length; j++){
                pointMat[i][j] = sc.nextInt();
            }
            
        } 

        
            Arrays.sort(pointMat, new Comparator<int[]>() {
            public int compare(int[] a, int[] b) {
                return Integer.compare(a[0], b[0]); 
            }
           });
        
        
        
        for(int i=1; i<pointMat.length; i++){
            perimeter += (new DistanceData(pointMat[i][0],pointMat[i][1],pointMat[i-1][0],pointMat[i-1][1])).distance;
            
        }
        
        System.out.println("The Perimeter of the bowl is : " + perimeter);
        
    }
}

