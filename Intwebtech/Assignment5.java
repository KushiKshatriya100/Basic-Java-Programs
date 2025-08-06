/*Write a MenuDriven Program to design False Voting Machine According to Given options */
import java.util.Scanner;
public class Assignment5 {
    private int rCount;
    private int gCount;
    private int bCount;
    private int tCount;
    Assignment5(){
        this.rCount =0;
        this.gCount =0;
        this.bCount =0;
        this.tCount =1;
    }
    void falseVoting(int ch){
        if(tCount%3==0 || tCount%5==0 || tCount%7==0){
            ch=2;
        }
        switch(ch){
            case 1:
                rCount++;
                tCount++;
                System.out.println("Red Count");
                break;
            case 2:
                gCount++;
                tCount++;
                System.out.println("Green Count");
                break;
            case 3:
                bCount++;
                tCount++;
                System.out.println("Blue Count");
                break;
            default :
                System.out.println("Invalid Choice");
                break;
        }
    }
    void showCandidate(){
        System.out.println("Red Party Vote Count : "+ rCount);
        System.out.println("Green Party Vote Count : "+ gCount);
        System.out.println("Blue Party Vote Count : "+ bCount);
    }
    void showResult(){
        System.out.println("Total Vote Count : " + (tCount-1));
    }
    public String toString(){
        return "Khushi";
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        Assignment5 as = new Assignment5();
        int choice,ch;
        do{
            System.out.println("Servies : ");
            System.out.println("1. Vote Caste\n2. Show Candidate\n3. Show Result\n4. Exit");
            System.out.println("Enter Your Choice : ");
            choice = sc.nextInt();
            switch(choice){
                case 1 :
                    System.out.println("Whom to go to Vote\n1. Red Party\n2. Green Party\n3. Blue Party");
                    System.out.println("Enter Your Choice");
                    ch=sc.nextInt();
                    as.falseVoting(ch);
                    System.out.print("Your Vote is Casted to ");
                    if(ch==1){
                        System.out.print(" Red Party\n");
                    }
                    else if(ch==2){
                        System.out.print(" Green Party\n");
                    }
                    else if(ch==3){
                        System.out.print(" Blue Party\n");
                    }
                    break;
                case 2 :
                    System.out.println();
                    as.showCandidate();
                    break;
                case 3 :
                    System.out.println();
                    as.showResult();
                    break;
                case 4 :
                    System.out.println("Thankyou!");
                    break;
                default :
                    System.out.println("Invalid Input");
                    break;
            }
         
        }while(choice!=4);
    }
}
