package reservationsystem;
import java.util.Scanner;
public class Train {
    Train trainStorage[] = new Train[20];
    int trainId;
    private static int counter=20;
    private static int index=0;
    String trainName;
    String source;
    String destination;
    static int seatAvailability=20;
    String departureTime;

    public Train(){}
    public void setTrainDetails(Scanner sc){
        Train t = new Train();  
        t.trainId = getTrainId();
        System.out.println("Enter TrainName : ");
        t.trainName = sc.nextLine();
        System.out.println("Enter Source Station : ");
        t.source = sc.nextLine();
        System.out.println("Enter Destination Station : ");
        t.destination = sc.nextLine();
        Train.seatAvailability = getSeatAvailability();
        System.out.println("Enter Departure Time : ");
        t.departureTime = sc.nextLine();
        trainDatabase(t);
    }

    public int getTrainId(){
        return ++counter;
    }

    public int getSeatAvailability(){
        return seatAvailability--;
    }
    
    public Train[] trainDatabase(Train t){
        trainStorage[index++]=t;
        return trainStorage;
    }
    public void getTrainDetails(){
        System.out.println("Sr.\tTrainId\t TrainName\tSource\t Destination\tSeats\t DepartureTime");
        for(int i=0; i<index; i++){
            System.out.println(i+1 + " " + trainStorage[i] );
        }
    }

    public String toString(){
        return   trainId + " \t " + trainName + " \t " + source + "\t " + destination + " \t " + seatAvailability +" \t " + departureTime;
    }

}
// public class driverManager1{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         Train t = new Train();
//         t.setTrainDetails(sc);
//         t.getTrainDetails();
//         t.setTrainDetails(sc);
//         t.getTrainDetails();

//     }
// }