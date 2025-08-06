/* Task : TO understand Static Keyword 
 * 
 * Why Java used the Static Keyword ?
 * Because it's indication " used to share the same variable or method of a given class "
 * 
 * Note : Special area reserved to store static data member is Known as *<-Method Area->*  
 * 
 * Static Class does not instantiated and only contain *Static Members*
 * 
 * Note: Static Member -> Static variable, Static Method , Block, or Nested class that is a part of a class and not an instance of a class
 * 
 * Static Method
 * 1. Static Method only call other Static Method 
 * 2. It can not call the Non Static method
 * 3. A Static Method directly call by the Class name Without having to create an Object of the class
 * 4. Static Method can only access the static variable
 * 5. Static Method only contain non Static variables   ->-> this is the reason behind this main method does not accept Static variable declaration but there is an existance to access the static variable but it is defined outside the method inside the class 
 * 6. static methods is when we reuse standard behavior across instances of different classes
 * 
 * Note: A Non Static Method can be call a Static or Non Static Method and Non Static method can call static or non static variable
 * Summery of the above two lines is the main method is Static if any variable declare outside the main method as well as other method also(globally declared variable) and inside the class must be Static then it is accessible inside the main method 
 * 
 * Non Static Method 
 * 1. A Non Static Method does contain Static and non Static variable both
 * 2. Non Static Method Directly access the Static Variable
 * 
 * Static Block
 * 1. Static Block is called firstly Before the Default Constructor calling when a object is created of a class
 * 2. Static Block called First when the class is called
*/

class StaticEx{
    static{
        System.out.println("Inside Static Block inside StaticEx");
    }
}
public class StaticKeyword1 {
    static{
        System.out.println("Inside the Static Block inside StaticKeyword");
    }
    public static void main(String args[]){
        StaticEx e1 = new StaticEx();
        System.out.println("Inside Main Class");
    }
    
}
