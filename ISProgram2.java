import java.util.Random;
import java.util.Scanner;

class Mat {
    String s;
    int[][] a;

    Mat() {
        a = new int[2][2];
        s = new String();
    }

    Mat(String s) {
        int len = s.strip().split(" ").length;
        int n = (int) Math.ceil(Math.sqrt(len));
        // int rem = (n * n) - len;
        // System.out.println(rem);
        a = new int[n][n];
    }
    
    void set() {
        int len = s.strip().split(" ").length;
        int a [] =Integer.parseInt( s.strip().split(" "));
        int n = (int) Math.ceil(Math.sqrt(len));
        int rem = (n * n) - len;
        System.out.println(rem);
        


        for (int i = 0; i < n; i++)
            for (int j = 0; j <n; j++)
                a[i][j] = ;
    }

    void disp() {
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++)
                System.out.print(a[i][j] + "\t");
            System.out.println();
        }
        System.out.println();
    }

    int det() {
        int d = 0;
        if (a.length == 1)
            return a[0][0];
        int sign = 1;
        for (int i = 0; i < a.length; i++) {
            d += sign * a[0][i] * cofactor(0, i).det();
            sign = -sign;
        }
        return d;
    }

    Mat cofactor(int r, int c) {
        int n = a.length;
        int row = 0;
        int col = 0;
        Mat t = new Mat(n - 1);
        for (int i = 0; i < n; i++) {
            if (i == r)
                continue;
            for (int j = 0; j < n; j++)
                if (j != c)
                    t.a[row][col++] = a[i][j];
            row++;
            col = 0;
        }
        return t;
    }

    int mulInv(int n) {
        int a = n, b = 26, q, r, t1 = 1, t2 = 0, t;
        do {
            q = a / b;
            r = a - q * b;
            a = b;
            b = r;
            t = t1 - q * t2;
            t1 = t2;
            t2 = t;
        } while (r != 0);
        if (a == 1)
            return mod(t1);
        else
            return -1;
    }

    int mod(int n) {
        n = n % 26;
        n = (n + 26) % 26;
        return n;
    }

    Mat matMod() {
        Mat t = new Mat(a.length);
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < a.length; j++)
                t.a[i][j] = mod(a[i][j]);
        return t;
    }

    Mat adj() {
        Mat t = new Mat(a.length);
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < a[i].length; j++)
                t.a[j][i] = (int) Math.pow(-1, i + j) * cofactor(i, j).det();
        t = t.matMod();
        return t;
    }

    Mat inv() {
        int n = mulInv(det());
        if (n == -1) {
            System.out.println("No inverse");
            return new Mat(0);
        } else {
            Mat t = adj();
            for (int i = 0; i < a.length; i++)
                for (int j = 0; j < a[i].length; j++)
                    t.a[i][j] = n * t.a[i][j];
            return t.matMod();
        }
    }

    Mat mul(Mat m) {
        Mat t = new Mat(a.length);
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < a[i].length; j++)
                for (int k = 0; k < a.length; k++)
                    t.a[i][j] += a[i][k] * m.a[k][j];
        return t.matMod();
    }

    Mat enc(Mat k) {
        return mul(k).matMod();
    }

    Mat dec(Mat k) {
        return mul(k.inv()).matMod();
    }

}

public class ISProgram2 {
    public static void main(String[] scs) {
        Mat k = new Mat(3);
        
        k.set();
        // m1.disp();
        while (k.mulInv(k.det()) == -1) {
            k.set();
        }
        System.out.println(" K Matrix : ");
        k.disp();
        Mat p = new Mat(3);
        p.set();
        System.out.println(" P Matrix : ");
        p.disp();
        Mat c = p.enc(k);
        System.out.println(" C Matrix : ");
        c.disp();
        
        Mat p1 = c.dec(k);
        System.out.println(" P1 Matrix : ");
        p1.disp();
    }
}