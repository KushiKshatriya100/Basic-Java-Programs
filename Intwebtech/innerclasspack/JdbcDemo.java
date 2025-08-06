package innerclasspack;
public class JdbcDemo {
    public static void main(String args[]) throws ClassNotFoundException , InstantiationException,IllegalAccessException
    {
        System.out.println("Hello World!");
        Class.forName("innerclasspack.Pqr");
    }
}

class Pqr{
    static{
        System.out.println("In Static Block!");
    }
    //Instance block
    {
        System.out.println("In Instance Block!");
    }
}
