
// /*Write a Menu Driven Program for Center Allotement of any Exam According to Given Option
//  * 1. Candidate Registration
//  * 2. Enter Choice for Centre
//  * 3. Show Candidate 
//  * 4. Show Centre Details
//  * 5. Show All Centre
//  * 6. Exit
//  */

// import java.util.Scanner;
// import java.lang.Math;

// class Details {
//     final protected Details Database[] = new Details[20];
//     static protected int index = 0;
//     static protected int ROLLNO = 99;
//     protected int enrollment;
//     protected String name, dept, course, centreData;

//     public int getEnrollment() {
//         enrollment = (int) (Math.random() * 10000000);
//         return enrollment;
//     }

//     public int getRoll() {
//         int rollno = ROLLNO+1;
//         return rollno;
//     }

//     Details() {
//         this.enrollment = getEnrollment();
//         this.ROLLNO = getRoll();
//         this.name = null;
//         this.dept = null;
//         this.course = null;
//         this.centreData = "Pending";
//     }


//     public String toString() {
//         String msg = "| Enrollment : " + enrollment + "| RollNumber : " + ROLLNO + "| Candidate Name : " + name;
//         msg += "| Department " + dept + "| Course : " + course + "| CentreName : " + centreData + " |";
//         return msg;
//     }

//     public void storage(Centre s) {
//         Database[index] = s;
//         index++;
//     }
// }

// class Candidate extends Details {
//     public void candidateRegistration(Scanner sc) {
//         System.out.println("Enter Candidate Name : ");
//         this.name = sc.next();
//         System.out.println("Enter Department Name : ");
//         this.dept = sc.next();
//         System.out.println("Enter Course : ");
//         this.course = sc.next();
//     }

//     public void showSpecificCandidateDetails(Scanner sc) {
//         System.out.println("Enter Rollno : ");
//         boolean flag = false;
//         int rn = sc.nextInt();
//         for (int i = 0; i < index && flag == false; i++) {
//             if (rn == Database[i].ROLLNO) {
//                 System.out.print(Database[i] + "\n");
//                 flag = true;
//             }
//         }
//         if (flag == true) {
//             System.out.println("Record Successfully Fetched\n");
//         } else {
//             System.out.println("Student is not Registered\n");
//         }
//     }

//     public void showCandidates() {
//         for (int i = 0; i < index; i++) {
//             System.out.println(Database[i] + "\n");
//         }
//     }

// }

// class Centre extends Candidate {

//     String centreName[] = { "Bhopal", "Indore", "Gwalior", "Delhi", "Mandsaur" };
//     static int cenCapacityArray[] = { 0, 1, 0, 0, 0 };
//     static int cenOccupy[] = { 0, 0, 0, 0, 0 };

//     public String centreChoice(Scanner sc) {
//         System.out.println("Enter Enrollment Number : ");
//         int en1 = sc.nextInt();
//         int count = 0;
//         if (enrollment == en1) {
//             System.out.println("Enter Three Centre Preference ");
//             int num;
//             for (int i = 0; i < 4 || (i == 3 && count == 0); i++) {
//                 if (i < 3) {
//                     System.out.println("Choose \n1. Bhopal\n2. Indore\n3. Gwalior\n4. Delhi\n5. Mandsaur\n");
//                     num = sc.nextInt();
//                 } else {
//                     num = 3;
//                 }
//                 if (num >= 1 && num <= 5) {
//                     if (cenCapacityArray[num - 1] > 0 && count == 0 || count == 0 && i == 3) {
//                         if (i == 3) {
//                             for (int j = 0; j < cenCapacityArray.length && count == 0; j++) {
//                                 if (cenCapacityArray[j] > 0) {
//                                     centreData = centreName[j];
//                                     cenOccupy[j] += 1;
//                                     cenCapacityArray[j] -= 1;
//                                     count++;
//                                 }
//                             }
//                         } else {
//                             centreData = centreName[num - 1];
//                             cenOccupy[num - 1] += 1;
//                             cenCapacityArray[num - 1] -= 1;
//                             count++;
//                         }
//                     }
//                 } else {
//                     System.out.println("Invalid Choice");
//                     i--;
//                 }
//             }
//             if (count == 0) {
//                 System.out.println("Centre is not Available");
//             }
//         } else {
//             System.out.println("Enrollment is Not Matched");
//         }
//         return centreData;
//     }

//     public void showSpecificCentreData(Scanner sc) {
//         System.out.println("Choose \n1. Bhopal\n2. Indore\n3. Gwalior\n4. Delhi\n5. Mandsaur\n");
//         int ind = sc.nextInt();
//         System.out.print("Centre\t\tFree\tOccupied\tTotal\n");
//         System.out.print(centreName[ind - 1] + "\t  \t"
//                 + ((cenCapacityArray[ind - 1] + cenOccupy[ind - 1]) - (cenOccupy[ind - 1]))
//                 + "\t" + cenOccupy[ind - 1] + "\t"
//                 + cenCapacityArray[ind - 1] + "\n");

//     }

//     public void showAllCentreData() {
//         System.out.println();
//         System.out.print("Centre\tFree\tOccupied\tTotal\n");
//         for (int i = 0; i < cenCapacityArray.length; i++) {
//             System.out.print(centreName[i] + "\t   \t" + ((cenCapacityArray[i] + cenOccupy[i]) - cenOccupy[i]) + "\t"
//                     + cenOccupy[i] + "\t"
//                     + (cenCapacityArray[i] + cenOccupy[i]) + "\n");
//         }
//         System.out.println();
//     }

// }

// public class CentreManagement {
//     public static void main(String args[]) {
//         Scanner sc = new Scanner(System.in);
//         Centre s1 = new Centre();
//         int choice;
//         do {
//             System.out.println(
//                     "Enter Choice \n1. Candidate Registration\n2. Enter Choice for Centre\n3.Show Candidate\n4.Show Centre Details\n5. Show All Centre\n6. Exit\n");
//             choice = sc.nextInt();
//             switch (choice) {
//                 case 1:
//                     System.out.println("Candidate Registration");
//                     s1.candidateRegistration(sc);
//                     s1.storage(s1);
//                     break;
//                 case 2:
//                     System.out.println("Enter Choice for Centre");
//                     s1.centreChoice(sc);
//                     break;
//                 case 3:
//                 System.out.println("Show Candidate");
//                     s1.showCandidates();
//                     break;
//                 case 4:
//                     System.out.println("Show Centre Details");
//                     s1.showSpecificCentreData(sc);
//                     break;
//                 case 5:
//                     System.out.println("Show All Centre");
//                     s1.showAllCentreData();
//                     break;
//                 case 6:
//                     System.out.println("Thankyou!");
//                     break;
//                 default:
//                     System.out.println("Enter a Valid Choice");
//                     break;
//             }

//         } while (choice != 6);

//         sc.close();
//     }
// }
