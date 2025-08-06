package mythreadpack;

class Counter {
    int count;
    public synchronized void increment(){
        count++;
    }
}

public class DataInconsistencyThreadDemo {
    public static void main(String args[]){
        Counter obj = new Counter();

        System.out.println("Hello , i am kushi kshatriya!");

        Runnable obj1 = ()->{
            for(int i=0;i<50909; i++){
                 obj.increment();
            }
        };

        Runnable obj2 = ()->{
            for(int i=0; i<5234; i++){
                obj.increment();
            }   
        };

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();


        try {
            t1.join();  // Wait for t1 to finish
            t2.join();  // Wait for t2 to finish
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("The value of the counter is : " + obj.count);

    }

    
}


// class A extends Thread{
//     public void run(){
//         for(int i=0; i<10; i++){
//             System.out.println("Hello       " + i);
//             try {
//                 Thread.sleep(20);
//             } catch (InterruptedException e) {
//                 e.printStackTrace();
//             }
//         }
//     }
// }
// class B extends Thread{
//     public void run(){
//         for(int i=0; i<10; i++){
//             System.out.println("Hii                " + i);
//             try{
//             this.setPriority(10);
//             }catch(IllegalArgumentException e){
//                 e.printStackTrace();
//             }
//         }
//     }
// }

// public class DataInconsistencyThreadDemo{
//     public static void main(String args[]){
//         A obj1 = new A();
//         B obj2 = new B();

//         obj1.start();
//         obj2.start();
//     }
// }