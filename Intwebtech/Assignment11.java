// /*Write a program to exchange element of Square Matrix in Column Major according to given condition
//  * (i) First Element and last element average then subtract by this first and last element one by one and store their own place at the first and last place .
//  */

// public class Assignment11 {
//     public static void main(String args[]){
//         float array[][] ={{2,3,5,6},{3,5,1,6},{5,3,2,6},{3,5,9,1}};
//         int n=array.length-1;
//         for(int i=0; i<=n; i++){
//             for(int j=0; j<=n; j++){
//                 float avg=((array[i][j]+array[n-i][n-j])/2);  
//                 array[i][j]=array[i][j]-avg;
//                 array[n-i][n-j]=array[n-i][n-j]-avg;
//             }
//         }
//         for(int i=0; i<=n; i++){
//             for(int j=0; j<=n; j++){
//                 System.out.print(array[i][j]+"\t");
//             }
//             System.out.println();
//         }
//     }
// }


/*Write a program to exchange element of Square Matrix in Column Major according to given condition
 * (i) First Element and last element average then subtract by this first and last element one by one and store their own place at the first and last place .
 */

 public class Assignment11 {
    public static void main(String args[]){
        float array[][] ={{2,3,5,6},{3,5,1,6},{5,3,2,6},{3,5,9,1}};
        int n=array.length-1;
        for(int i=0; i<=n; i++){
            for(int j=0; j<=n; j++){
                float avg=((array[j][i]+array[n-j][n-i])/2);  //(00,44)(10,34)(20,24)(30,14)(40,04)
                array[j][i]=array[j][i]-avg;
                array[n-j][n-i]=array[n-j][n-i]-avg;
            }
        }
        for(int i=0; i<=n; i++){
            for(int j=0; j<=n; j++){
                System.out.print(array[j][i]+"\t");
            }
            System.out.println();
        }
    }
}
