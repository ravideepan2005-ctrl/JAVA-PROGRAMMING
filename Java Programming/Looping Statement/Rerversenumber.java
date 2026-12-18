import java.util.*;
class Reversenumber {
    public static void main (String []args)
    {
        Scanner obj = new Scanner (System.in);
        int a = obj.nextInt();
        int rev = 0;
        while (a != 0)
        {
            int digit = a % 10;
            rev = rev*10+digit;
            a=a/10;
        }
        System.out.print(rev+" ");
    }
}