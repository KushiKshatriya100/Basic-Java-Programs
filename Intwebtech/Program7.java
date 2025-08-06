public class Program7{
    public static void main(String args[]){
        System.out.println("Hello i am khushi kshatriya ");
        int num=100;
        for(int i=1; i<=num; i++){
            if(checkPrime(i) == false){
                System.out.print(i + " ");
            }
        }
    }
    public static boolean checkPrime(int num){
        boolean flag= false;
        if(num==0 || num==1){
            flag=true;
            return flag;
        }else{
            for(int i=2; i<=num/2; i++){
                if(num%i == 0){
                    flag=true;
                    break;
                }
            }
        }
        return flag;
    }
}