package reservationsystem;
import java.util.Scanner;
public class Passenger{
    Passenger passengerStorage[] = new Passenger[20];
    int passengerId;
    private static int counter=10;
    static int index = 0;
    String passengerName;
    int age;
    String gender;
    String address;
    public Passenger(){}
    public void insertPassengerDetails(Scanner sc){
        Passenger p =new Passenger(); 
        p.passengerId = getpassengerId();
        System.out.println("Enter Passenger Name : ");
        p. passengerName = sc.nextLine();
        System.out.println("Age : ");
        p.age =sc.nextInt();
        sc.nextLine();
        System.out.println("Gender : Male/Female ");
        p.gender = sc.nextLine();
        System.out.println("Address : ");
        p.address =  sc.nextLine();
        passengerDatabase(p);
    }
    public void updateAddress(int passengerId, String newAddress){
        passengerStorage[passengerId].address=newAddress;
        System.out.println("Address Updated Successfully\n");
    }
    public Passenger[] passengerDatabase(Passenger p){
        passengerStorage[index++]=p;
        return passengerStorage;
    }

    public int getpassengerId(){
        return ++counter;
    }
    
    public void showPassengerDetails(){
        System.out.println("PassengerId \t Name \t Age \t  Gender \t Address ");
        for(int i=0; i<index; i++){
            System.out.println(i+1 + " " + passengerStorage[i]  );
        }
    }

    public String toString(){
        return passengerId +" \t" + passengerName +" \t "+ age +"\t"+ gender +"\t "+ address;
    }
}
// public class driverManager {
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         Passenger p1= new Passenger();
//         p1.insert(sc);
//         p1.showPassengerDetails();
//         p1.insert(sc);
//         p1.showPassengerDetails();
//     }
// }
