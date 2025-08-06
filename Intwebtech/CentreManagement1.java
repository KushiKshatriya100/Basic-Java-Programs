
/*Write a Menu Driven Program for Center Allotement of any Exam According to Given Option
 * 1. Candidate Registration
 * 2. Enter Choice for Centre
 * 3. Show Candidate 
 * 4. Show Centre Details
 * 5. Show All Centre
 * 6. Exit
 */

 import java.util.Scanner;
 import java.lang.Math;
 
 class Details {
     
     static protected int index = 0;
     static protected int ROLLNO = 99;
     protected int enrollment;
     protected String name, dept, course, centreData;
     static protected int srno=0;

     Details() {
        this.enrollment=0;
        this.ROLLNO=0;
        this.srno=0;
        this.name = null;
        this.dept = null;
        this.course = null;
        this.centreData = "Pending";
    }
 
     public int getEnrollment() {
         enrollment = (int) (Math.random() * 10000000);
         return enrollment;
     }
 
     public int getRoll() {
         int rollno = ROLLNO+1;
         return rollno;
     }
 

    public String toString() {
        
            String msg = "| Enrollment : " + enrollment + "| RollNumber : " + ROLLNO + "| Candidate Name : " + name;
         msg += "| Department " + dept + "| Course : " + course + "| CentreName : " + centreData + " |";
       
        return msg;
        
     }
    
     public void storage(Centre s,Details Database[]) {
         Database[index] = s;
         index++;
     }
 }
 
 class Candidate extends Details {
     public void candidateRegistration(Scanner sc) {
        super.enrollment= getEnrollment();
        super.ROLLNO = getRoll();
        super.srno=srno+1;
         System.out.println("Enter Candidate Name : ");
         this.name = sc.next();
         System.out.println("Enter Department Name : ");
         this.dept = sc.next();
         System.out.println("Enter Course : ");
         this.course = sc.next();
     }
 
     public void showSpecificCandidateDetails(Scanner sc,Details Database[]) {
         System.out.println("Enter Rollno : ");
         boolean flag = false;
         int rn = sc.nextInt();
         for (int i = 0; i < index && flag == false; i++) {
             if (rn == Database[i].ROLLNO) {
                 System.out.print(Database[i] + "\n");
                 flag = true;
             }
         }
         if (flag == true) {
             System.out.println("Record Successfully Fetched\n");
         } else {
             System.out.println("Student is not Registered\n");
         }
     }
 
     public void showCandidates(Details Database[]) {

         for (int i = 0; i < index; i++) {
             System.out.println(Database[i] + "\n");
         }
     }
 
 }
 
 class Centre extends Candidate {
 
     String centreName[] = { "Bhopal", "Indore", "Gwalior", "Delhi", "Mandsaur" };
     static int cenCapacityArray[] = { 10, 11, 10, 10, 10 };
     static int cenOccupy[] = { 0, 0, 0, 0, 0 };
 
     public void centreChoice(Scanner sc, Details Database[]) {
         System.out.println("Enter Enrollment Number : ");
         int en1 = sc.nextInt();
         int count = 0;
         boolean flagEnroll=true;
         for(int l=0; (l<index && flagEnroll==true); l++){
            if(Database[l].enrollment == en1){
             System.out.println("Enter Three Centre Preference ");
             int num;
             for (int i = 0; i < 4 || (i == 3 && count == 0); i++) {
                 if (i < 3) {
                     System.out.println("Choose \n1. Bhopal\n2. Indore\n3. Gwalior\n4. Delhi\n5. Mandsaur\n");
                     num = sc.nextInt();
                 } else {
                     num = 3;
                 }
                 if (num >= 1 && num <= 5) {
                     if (cenCapacityArray[num - 1] > 0 && count == 0 || count == 0 && i == 3) {
                         if (i == 3) {
                             for (int j = 0; j < cenCapacityArray.length && count == 0; j++) {
                                 if (cenCapacityArray[j] > 0) {
                                     centreData = centreName[j];
                                     cenOccupy[j] += 1;
                                     cenCapacityArray[j] -= 1;
                                     count++;
                                 }
                             }
                         } else {
                             centreData = centreName[num - 1];
                             cenOccupy[num - 1] += 1;
                             cenCapacityArray[num - 1] -= 1;
                             count++;
                         }
                     }
                 } else {
                     System.out.println("Invalid Choice");
                     i--;
                 }
             }
             if (count == 0) {
                 System.out.println("Centre is not Available");
             }
             flagEnroll=false;
             Database[l].centreData=centreData;
            }
            
        }
        if(flagEnroll==true){
            System.out.println("Enrollment is Not Matched");
        }
             
        //  return centreData;
     }
 
     public void showSpecificCentreData(Scanner sc) {
         System.out.println("Choose \n1. Bhopal\n2. Indore\n3. Gwalior\n4. Delhi\n5. Mandsaur\n");
         int ind = sc.nextInt();
         System.out.print("Centre\t\tFree\tOccupied\tTotal\n");
         System.out.print(centreName[ind - 1] + "\t  \t"
                 + ((cenCapacityArray[ind - 1] + cenOccupy[ind - 1]) - (cenOccupy[ind - 1]))
                 + "\t" + cenOccupy[ind - 1] + "\t"
                 + cenCapacityArray[ind - 1] + "\n");
 
     }
 
     public void showAllCentreData() {
         System.out.println();
         System.out.print("Centre\tFree\tOccupied\tTotal\n");
         for (int i = 0; i < cenCapacityArray.length; i++) {
             System.out.print(centreName[i] + "\t   \t" + ((cenCapacityArray[i] + cenOccupy[i]) - cenOccupy[i]) + "\t"
                     + cenOccupy[i] + "\t"
                     + (cenCapacityArray[i] + cenOccupy[i]) + "\n");
         }
         System.out.println();
     }
 
 }
 
 public class CentreManagement1 {
     public static void main(String args[]) {
         Scanner sc = new Scanner(System.in);
         Centre s1 = new Centre();
         Centre Database[] = new Centre[20];
         int i=0;
         while(i<20){
         
         int choice;
         do {
             System.out.println(
                     "Enter Choice \n1. Candidate Registration\n2. Enter Choice for Centre\n3.Show Candidate\n4.Show Centre Details\n5. Show All Centre\n6. Exit\n");
             choice = sc.nextInt();
             switch (choice) {
                 case 1:
                     System.out.println("Candidate Registration");
                     Database[i] = new Centre();
                     Database[i].candidateRegistration(sc);
                     Database[i].storage(Database[i],Database);
                     i++;
                     break;
                 case 2:
                     System.out.println("Enter Choice for Centre");
                     s1.centreChoice(sc,Database);
                     
                     break;
                 case 3:
                 System.out.println("Show Candidate");
                     s1.showCandidates(Database);
                     break;
                case 7:
                    System.out.println("Show Specific Candidate Details ");
                    s1.showSpecificCandidateDetails(sc, Database);
                    break;
                 case 4:
                     System.out.println("Show Centre Details");
                     s1.showSpecificCentreData(sc);
                     break;
                 case 5:
                     System.out.println("Show All Centre");
                     s1.showAllCentreData();
                     break;
                 case 6:
                     System.out.println("Thankyou!");
                     break;
                 default:
                     System.out.println("Enter a Valid Choice");
                     break;
             }
 
         } while (choice != 6);
         if(choice==6){
            System.out.println("Parmanently Exit Thanks for coming!");
            return;
         }
        }
         sc.close();
     }
 }
 