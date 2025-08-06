package mythreadpack;
class MyThread extends Thread{
    String msg;
    MyThread(){
        System.out.println("Thread Created");
        start();
    }
    public void run(){
        System.out.println("Thread Running");
    }
}
public class ThreadDemo{
    public static void main(String args[]){
        System.out.println("Main Thread Start");
        MyThread th = new MyThread();
        System.out.println("Main Thread End");
    }
}


