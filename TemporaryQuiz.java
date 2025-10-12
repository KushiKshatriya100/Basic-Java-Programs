public class TemporaryQuiz{
    public static void main(String args[]){
        int result = 10;
        result += (result--) + (++result);
        System.out.print(result);
    }
}