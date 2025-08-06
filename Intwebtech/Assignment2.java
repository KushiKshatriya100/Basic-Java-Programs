public class Assignment2 {
    int fact(int num){
        int temp=1;
        if(num>=1)
            for(int i=num; i>=1; i--){temp=temp*i;}
        else return -1;
        return temp;
    }
    int square(int num){return num*num;}
    int cube(int num){return num*num*num;}
    public static void main(String args[]){
        Assignment2 obj=new Assignment2();
        int choice=Integer.parseInt(args[0]);
        int num = Integer.parseInt(args[1]);
        switch(choice){
            case 1:
            System.out.println("The Factorial of "+num+" is : "+ obj.fact(num));
            break;
            case 2:
            System.out.println("The Square of "+num+" is : "+ obj.square(num));
            break;
            case 3:
            System.out.println("The Cube of "+num+" is : "+ obj.cube(num));
            break;
            default:
            System.out.println("Invalid Input Choice ");
            break;
        }
    }
}
