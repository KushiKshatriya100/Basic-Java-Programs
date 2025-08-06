//Task :- 1. LeetCode Problem
/**Which takes and integer value and gives the result as Reverse of the number
 * 1. It can also work with negative number and give the resultant is positive number
 * 2. It can also work that type of number which take an integer number and the resultant is a long integer number then it gives the Zero
 */
class Program5 {
    public static  void main(String args[]) {
        int x=-123;
        long res = 0;
        int rem;
        boolean flag = true;
        int range2 = (int) Math.pow(2, 31);
        int range1 = -(range2 + 1);
        if (x <= range2 && x >= range1) {
            if (x < 0) {
                x = Math.abs(x);
                flag = false;
            }
            while (x > 0) {
                rem = x % 10;
                res = res * 10 + rem;
                x = (x - rem) / 10;
            }
        } else {
            x = 0;
        }
        if (!(res <= range2 && res >= range1)) {
            x = 0;
        }
        else if (flag == false && x <= range2 && x >= range1) {
                x = (int)-res;
            }
        else{
            x=(int)res;
        }
       System.out.println("The number is : "+x);
    }
}