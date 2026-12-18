import java.util.*;
class arr {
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
        for (int i= 0;i<=a.length-1;i++)
        {
            System.out.print(a[i]+" ");
        }
    }
}