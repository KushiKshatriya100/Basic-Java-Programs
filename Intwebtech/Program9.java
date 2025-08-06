// class Laptop{
//     int id;
//     String name;
// }
// public class Program9 {
//     public static void main(String args[]){
//         System.out.println("Hello I am khushi kshatriya ");
//         Laptop obj = new Laptop();
//         obj.id=101;
//         obj.name="Lenovo";
//         System.out.println("The obj object HashCode is : " + obj.toString());
//     }
// }


// class A{
//     A(){
//         System.out.println("IN A SHOW .");
//     }
// }
// class B extends A{
//     B(){
//         System.out.println("IN B SHOW .");
//     }
// }
// public class Program9{
//     public static void main(String args[]){
//         // A obj1 = new A();
//         A obj2 = (A) new B();  //This is called UpCasting
//         B obj = (B) obj2;   // This is called DownCasting

//     }
// }



//Abstract Class
// abstract class  A{
//     int apple;
//     A(){
//         System.out.println("Hello I am A ");
//     }
//     // public String toString(){
//     //     return "A from the First Class via the toString method";
//     // }
//     abstract void show();
// }
// class B extends A{
    
//     B(int apple){
//         this.apple =apple;
//         System.out.println("I am B : " + apple);
//     }    
//     public void show(){
//         System.out.println("This is the show method design for the A abstract class  in where show is abstract method.");
//     }
// }
// public class Program9{
//     public static void main(String args[]){
//         // A obj1 = new A(); //You can't create an object of an abstract class
//         A obj = new B(10);
//         // B obj1 = (B) obj;
//         obj.show();
//         obj.apple=90;
//         obj.show();
//         System.out.println(obj.apple);
//         B obj1 = new B(80);
//     }
// }




//Inner Class Concept

// class A{
//     int p1;
//     A(int p1){
//         this.p1 = p1;
//         System.out.println("I am A => "+p1);
//     }
//     public void show(){
//         System.out.println("In A p1 is equal to  = > " + p1);
//     }
//     static class B{
//         int p2; 

//         B(int p2){
//             this.p2 = p2;
//             System.out.println("I am B => " + p2);
//         }
//     }
// }

// public class Program9{
//     public static void main(String args[]){
//         System.out.println("We are in main");
//         // A obj = new A(10);
//         // A.B obj1 = obj.new B(20);
//         A.B obj1 = new A.B(15);
//     }
// }



//Annonyms Class
// class A{
//     public A(){
//         System.out.println("I am in A");
//     }
//     public void show(){
//         System.out.println("You are in A show");
//     }
// }
// public class Program9{
//     public static void main(String args[]){
//         System.out.println("We are in main");
//         A obj1 = new A();
//         A obj = new A(){
//             public void show(){
//                 System.out.println("You are in new Show");
//             }
//         };
//         obj.show();
//         obj1.show();

//     }
// }






//Abstract + Annonymus

// abstract class A{
//     public abstract void show();
// }

// public class Program9{
//     public static void main(String args[]){
//         System.out.println("We are in main");
//         A obj = new A(){
//             public void show(){
//                 System.out.println("Hello i am show of Anonymus");
//             }
//         };
//         obj.show();

//     }
// }



// class Computer{
//     public void code(){

//     }
// }
// class Laptop extends Computer{
//     public void code(){
//         System.out.println("Okie ....... Code , Compile and Run ");
//     }
// }
// class Desktop extends Computer{
//     public void code(){
//         System.out.println("Okie ....... Code , Compile and Run :  Faster");
//     }
// }
// class Developer{
//     public void devApp(Computer comp){
//         comp.code();
//         System.out.println("I am Developping");
//     }
// }

// public class Program9{
//     public static void main(String args[]){
//         System.out.println("We are in main");
//         Computer lap = new Laptop();
//         Computer desk = new Desktop();
//         Developer dev = new Developer();
//         dev.devApp(desk);     

//     }
// }


interface A{
    public void show();
}
interface C{
    public void run();
}
interface E extends C{
    // public void run();
}
class B implements A,E{
    public void show(){
        System.out.println("Hello i am A's Show");
    }
    public void run(){
        System.out.println("Hey, now i am C's and i am running");
    }
}
public class Program9{
    public static void main(String args[]){
        A obj = new B();
        C obj1 = new B();
        B obj2 = new B();
        obj.show();
        obj1.run();

        obj2.show();
        obj2.run();
    }
}