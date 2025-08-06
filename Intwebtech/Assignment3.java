/*Write a program to accept n numbers from command line and display numbers having minimum and maximum Diversions from Average of Given Numbers. */
import java.lang.Math;
public class Assignment3 {
    private float min;
    private float max;
    Assignment3(){
        this.min=Float.MAX_VALUE;
        this.max=Float.MIN_VALUE;
    }
    float average(int a[], float n) {
        int sum = 0;
        for (int i = 0; i < n; i++) 
            sum = sum + a[i];
        float x = (float)(sum / n);
        return x;
    }
    void diversion(int a[], int n, float avg) {
        float var;
        for (int i = 0; i < n; i++) {
            var = Math.abs(avg-a[i]);
            min = Math.min(var, min);
            max = Math.max(var, max);
        }
    }
    @Override
    public String toString(){
        String msg = "Minimum Diversion " + min;
        msg += "\nMaximum Diversion " + max;
        return msg; 
    }
    public static void main(String s[]) {
        Assignment3 as = new Assignment3();
        int n = s.length;
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = Integer.parseInt(s[i]);
        }
        as.diversion(a, n, as.average(a, n));
        System.out.println(as);
    }
}





// /*Write a program to accept n numbers from command line and display numbers having minimum and maximum Diversions from Average of Given Numbers. */
// import java.lang.Math.*;

// public class Assignment3 {
//     Assignment3() {
//         // System.out.println("Constructor Called ");
//     }

//     float average(int a[], float n) {
//         int sum = 0;
//         for (int i = 0; i < n; i++) {
//             sum = sum + a[i];
//         }
//         float x = (float)(sum / n);
//         return x;
//     }

//     void diversion(int a[], int n, float avg) {
//         float max = avg - a[0];
//         float min = avg - a[0];
//         float var;
//         for (int i = 0; i < n; i++) {
//             var = avg - a[i];
//             var = Math.abs(var);
//             min = Math.min(var, min);
//             max = Math.max(var, max);
//         }
//         System.out.println("Minimum Diversion : " + min);
//         System.out.print("Maximum Diversion : " + max);
//     }
//     public String toString(){
//         String msg = 
//     }
//     public static void main(String s[]) {
//         Assignment3 as = new Assignment3();
//         int n = s.length;
//         int a[] = new int[n];
//         for (int i = 0; i < n; i++) {
//             a[i] = Integer.parseInt(s[i]);
//         }
//         as.diversion(a, n, (float)(as.average(a, n)));

//     }
// }
