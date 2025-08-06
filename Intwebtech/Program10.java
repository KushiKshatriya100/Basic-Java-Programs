// // import java.util.Scanner;

// // enum Status{
// //     Running, Failed, Pending , Success;
// // }
// // public class Program10 {
// //     public static void main(String args[]){
// //         System.out.println("Hello i am khushi kshatriya");
// //         Status s = Status.Running;
// //         System.out.println(s.getClass().getAnnotatedSuperclass());
// //         System.out.println(s.ordinal());
// //         Status s1 = Status.Pending;
// //         System.out.println(s1.ordinal());

// //         //if you want to print all the status here so

// //         Status[] ss = Status.values();

// //         for(Status s2 : ss){
// //             System.out.println(s2);
// //         }

// //         // Scanner sc = new Scanner(System.in);
// //         // String s5 = sc.next();

// //         Status s4= Status.Pending;
// //         if(s4 == Status.Running){
// //             System.out.println("All Good!");
// //         }else if(s4 == Status.Pending){
// //             System.out.println("Try Again!");
// //         }else if(s4 == Status.Failed){
// //             System.out.println("Wait");
// //         }else{
// //             System.out.println("Done!");
// //         }

// //         Status s6 = Status.Success;
// //         switch(s6){
// //             case Running:
// //                 System.out.println("All Good!");
// //                 break;
// //             case Pending:
// //                 System.out.println("Try Again!");
// //                 break;
// //             case Failed:
// //                 System.out.println("Wait!");
// //                 break;
// //             case Success:
// //                 System.out.println("Done!");
// //                 break;
// //             default :
// //                 System.out.println("Actually this is not the case!");
// //                 break;
// //         }
        


// //     }
// // }


// enum Laptop{
//     Lenovo(55000),Surface,  HP(1500000),MacBook(200000),Asus(78000),ThinkPad;
//     private int price;

//     private Laptop(){
//         this.price =500;
//         System.out.println("In Normal Laptop : " + this.name());
//     }
    
//     private Laptop(int price) {
//         this.price = price;
//         System.out.println("In Laptop : " + this.name());
//     }

//     public int getPrice() {
//         return price;
//     }

//     public void setPrice(int price) {
//         this.price = price;
//     }
// }

// public class Program10{
//     public static void main(String args[]){
//         Laptop lap = Laptop.MacBook;
//         System.out.println(lap);
//         System.out.println(lap.getPrice());
//         lap.setPrice(900000);
//         System.out.println(lap.getPrice());

//     }
// }












// //Lamda Expression
// @FunctionalInterface
// interface A{

//     int add(int num1, int num2);
//     // int sum(int num1, int num2);  //Only single method required
// }
// // @FunctionalInterface
// interface B{
//     void show();
// }

// public class Program10{
//     public static void main(String agrs[]){
//         A obj = (int num1, int num2) -> num1 + num2;
        
//         System.out.println("The Summation of two numbers is : "+obj.add(9,4));
//         B obj1 =()->System.out.println("You are in show!");
//         obj1.show();

//     }
// }






//Errors
/*
 * 1. Compile Time Error
 * 2. Run Time Error-> Exception Handling
 * 3. Logical Error
 * 
 */


//Minimum Balance Exception


import java.util.Scanner;

class MinimumBalanceException extends Exception{
    public MinimumBalanceException(String str){
        super(str);
    }    
}
public class Program10{
    public static void main(String args[]){
        System.out.println("Hello it's me!");
        Scanner sc = new Scanner(System.in);
        int amt =20000;
        System.out.println("Enter the amount : ");
        int bal = sc.nextInt();
         
        try{
           
            if((amt-bal) < 200 ) {
                throw new MinimumBalanceException("Balance is not Sufficient !");
            }else{
                amt-=bal;
            }
        }catch(MinimumBalanceException e){
            System.out.println(e);
        }
        System.out.println("Your Current Amount is : " + amt);
    }
}
