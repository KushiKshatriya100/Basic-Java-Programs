// public class This1 {
//     int a;
//     int b;
//     int c;
//     This1(){}
//     This1(int a, int b, int c){
//         this.a=a;
//         this.b=b;
//         this.c=c;
//     }

//     public String toString(){
//         String msg="a = " + a;
//                msg += ", b = "+ b;
//                msg += ", c = "+ c;
//         return msg;
//     }
//     public static void main(String s[]){
//         This1 th = new This1();
//         This1 th1 = new This1(11,22,33);
//         System.out.println(th);
//         System.out.println(th1);
//     }
// }
// Source code is decompiled from a .class file using FernFlower decompiler.
public class This1 {
    public This1() {
    }
 
    public static void main(String[] var0) {
       for(int i = 0; i <20; i++) {
          System.out.println(i + " ");
          for(int j=0; j<i/3; j++){
            System.out.println(i+ " " +j + " ");
            for(int k=0; k<j*j; k++){
                System.out.println(i +" " + j +" " + k + " ");
            } 
          }
       }
 
    } 
 }
 