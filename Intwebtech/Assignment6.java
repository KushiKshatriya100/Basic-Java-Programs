/*Write a Program to illustrate following Mechanism to generate Electricity Bill */
import java.util.Scanner;
public class Assignment6 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Your Area 1. Urban 2. Rural ");
        int area=sc.nextInt();
        System.out.println("Enter your Gender 1. Male 2. Female ");
        int gender = sc.nextInt();
        System.out.println("Enter Your Electricity Unit");
        int unit=sc.nextInt();
        float bill=0;
        if(area==1){
            if(gender==1){
                  if(unit>=0 && unit<=100){
                    bill=unit*((float)(0.20));
                  }
                  else if(unit>100 && unit<=200){
                    bill=unit*((float)(1.00));
                  }
                  else if(unit>200 && unit<=500){
                    bill=(unit*((float)(5.00)))+100;
                  }
                  else if(unit>500){
                    bill=(unit*((float)(10.00)))+500;
                  }
                  else{
                    System.out.println("Unit Must be Positive");
                    return;
                  }
            }
            else if(gender==2){
                if(unit>=0 && unit<=100){
                    bill=00;
                  }
                  else if(unit>100 && unit<=200){
                    bill=unit*((float)(0.20));
                  }
                  else if(unit>200 && unit<=500){
                    bill=(unit*((float)(2.00)))+50;
                  }
                  else if(unit>500){
                    bill=(unit*((float)(5.00)))+200;
                  }
                  else{
                    System.out.println("Unit Must be Positive");
                    return;
                  }
            }
            else{
                System.out.println("Invalid Choice in Gender\n");
                return;
            }
        }
    

        else if(area==2){
            if(unit>=0 && unit<=100){
                  if(unit<=100){
                    bill=unit*((float)(0.10));
                  }
                  else if(unit>100 && unit<=200){
                    bill=unit*((float)(0.75));
                  }
                  else if(unit>200 && unit<=500){
                    bill=(unit*((float)(3.00)))+25;
                  }
                  else if(unit>500){
                    bill=(unit*((float)(7.00)))+150;
                  }
                  else{
                    System.out.println("Unit Must be Positive");
                    return;
                  }
            }
            else if(gender==2){
                if(unit>=0 && unit<=100){
                    bill=00;
                  }
                  else if(unit>100 && unit<=200){
                    bill=unit*((float)(0.20));
                  }
                  else if(unit>200 && unit<=500){
                    bill=(unit*((float)(2.00)));
                  }
                  else if(unit>500){
                    bill=(unit*((float)(5.00)))+100;
                  }
                  else{
                    System.out.println("Unit Must be Positive");
                    return;
                  }
            }
            else{
                System.out.println("Invalid Choice in Gender\n");
                return;
            }
        }

        else{
            System.out.println("Invalid Area");
            return;
        }

        System.out.println("Your Electricity Bill is : " + bill);
    }
}