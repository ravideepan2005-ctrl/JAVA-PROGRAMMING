import java.util.*;
class arrsum {
    public static void main(String[]args)
    {
        Scanner obj =new Scanner (System.in);
        System.out.print("Enter a size of array:");
        int n = obj.nextInt();
        int a[]= new int [n];
        for (int i = 0; i< 5; i++)
        {
            a [i]=obj.nextInt();
        }
        int sum=0;
        for (int i= 0;i<=a.length-1;i++)
        {
            sum+=a[i];
        }
        System.out.print(sum);
    }
}