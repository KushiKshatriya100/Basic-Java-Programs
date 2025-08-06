package reservationsystem;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
class Reservation {
    int reservationId ;
    static int counter = 30;
    Passenger p ;
    String t;
    static int numOfSeats=20;
    String reservationDate ;
    public void setReservationDetails(Scanenr sc){
        Reservation r = new Reservation();
        r.reservationId  = getreservationId();
        Reservation.numOfSeats = getNumOfSeats();
        r.t = getTrainDetails();
        DateTimeFormatter dt = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
        r.reservationDate = dt.format(now);
    }
    public int getreservationId(){
        return counter++;
    }
    public int getNumOfSeats(){
        return numOfSeats++;
    }
    public void getReservationDetails(){

    }
    void makeReservation(Passenger p, Train t, int seats){

    }
    void cancelReservation(){

    }
    void viewReservation(){

    }
    void updateReservation(){

    }
    
}
public class driverManager{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello i am kushi kshatriya");
    }
}