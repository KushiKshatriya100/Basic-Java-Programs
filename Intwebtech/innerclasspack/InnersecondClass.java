package innerclasspack;

class Outer{
    int r ;
    String name;
    Outer(){}
    Outer(int r, String name){
        this.r = r;
        this.name = name;
    }
    void display(){
        System.out.println(r + " " + name );
    }
    static class Inner{
        int r;
        String dob;
        Inner(){}
        Inner(int r, String dob){
            this.r = r;
            this.dob = dob;
        }
        void display(){
            System.out.println(r + " " + dob);
        }
    }
    static class Inner1{
        int r; 
        String subject;
        Inner1(){}
        Inner1(int r , String subject){
            this.r = r ;
            this.subject = subject;
        }
        void display(){
            System.out.println(r + " " + subject);
        }
    }
}
public class InnersecondClass {
    public static void main(String args[]){
        Outer o = new Outer(101,"Yash");
        Outer.Inner i1 = new Outer.Inner();
        Outer.Inner1 i2 = new Outer.Inner1();
    }
}
