public class CopyConstructor {
    int id;
    String name;
    float basic;
    CopyConstructor(){}
    CopyConstructor(int i, String n, float b){
        id=i;
        name=n;
        basic=b;
    }
    CopyConstructor(CopyConstructor c){
        id=c.id;
        name=c.name;
        basic=c.basic;
    }
    
    public static void main(String args[]){
        CopyConstructor c1 = new CopyConstructor(10,"Priya",(float)45.3);
        CopyConstructor c2 = new CopyConstructor(c1);
       

        System.out.println("Id= "+ c1.id + " Name = "+ c1.name + " Basic =" + c1.basic );
        System.out.println("Id= "+ c2.id + " Name = "+ c2.name + " Basic =" + c2.basic );

        
    }   
}
