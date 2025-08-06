/*Task : Example of Default Constructor and Parameterized Constructor
 * While Object created if Firstly navigate at Called Method  
 * 1. Called Method now it is call the its parent class which is object class at present in this example
 * 2. Object class variable initialized value According to java for ex. int = 0, string = null, float=0.0
 * 3. then desired Method again to override the default Object class variable intialization
 * Now Object Successfully Created with their perticular values
 * 
 * 
 * 
 * Properties of an Constructor
 * 1. Explicitly we can't define any return type of an Constructor
 * 2. Class name or Constructor name must be same
 * Note: While we create an object Classname and Constructor name will be same but here an Exception with this we can also create an object through Parent Classname and the Child Classname Constructor 
 * 3. This is called Automatically on Creation of Object
 */
public class Constructor1 {
    // static int num1 ;     //**1**
    // static int num2 ;
    // static String s1;
    int num1 ;
    int num2 ;
    String s1;
    Constructor1(){};       //Default Constructor
    Constructor1(int num1, int num2,String s1){      // Parameterized Constructor     //Constructor Overloading
       System.out.println(num1 + " " + num2 + " " + s1);
    }; 
    Constructor1(int num1, float num2,String s1){      // Parameterized Constructor   //Constructor Overloading
        num1 = 10;
        num2 = 20;
        s1 = "Kushi";
        System.out.println(num1 + " " + num2 + " " + s1);
    }; 
    public static void main(String args[]){
        Constructor1 c1= new Constructor1();    //Default Construcor Calling
        Constructor1 c3= new Constructor1(10,11,"Priya1"); 
        Constructor1 c2= new Constructor1(15,16,"Priya");     //Parameterized Constructor Calling
        
        //System.out.println(num1 + " " + num2 + " " + s1);        // if i want to call those nostatic variable it is not worked here because static method can not access non static variable
        
        // System.out.println(num1 + " " + num2 + " " + s1);   //**1**   //it is called if a decalre all global variable static static var
        
        
        
    }
}
