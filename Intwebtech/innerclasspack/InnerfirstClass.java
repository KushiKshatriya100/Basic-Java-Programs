/*In this Task We understood that how Inner Classes works in the case of Non Static classes */
package innerclasspack;

class Outer{
    int r;
    String name;
    Outer(){

    }
    Outer(int r, String name){
        this.r= r;
        this.name = name;
    }
    void show(){
        System.out.println(r + " " + name);
    }
    class Inner1{
        int r;
        String dob;
        Inner1(){}
        Inner1(int r, String dob,String name){
            this.r =r;
            this.dob = dob;
            Outer.this.name = name;
        }
        void show(){
            System.out.println(r + " " + dob + " " + name);
        }
    }
    class Inner2{
        int r; 
        String subject;
        Inner2(){}
        Inner2(int r, String subject){
            this.r = r;
            this.subject = subject;
        }
        void show(){
            System.out.println(r + " "+ subject);
        }
    }
}
public class InnerfirstClass{
    public static void main(String args[]){
        Outer o = new Outer(101, "John");
        o.show();

        Outer.Inner1 i1 = o.new Inner1(102,"20-04-2004","Priya");
        i1.show();
        Outer.Inner2 i2 = o.new Inner2(103,"TOC");
        i2.show();
    }
}