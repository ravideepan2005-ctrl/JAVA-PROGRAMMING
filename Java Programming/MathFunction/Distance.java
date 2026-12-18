import java.util.*;
class Distance {
    public static void main(String[]args){
        Scanner obj = new Scanner (System.in);
        System.out.print("Enter the Value of X1 :");
        int X1 = obj.nextInt();
        System.out.print("Enter the Value of X2 :");
        int X2 = obj.nextInt();
        System.out.print("Enter the Value of Y1 :");
        int Y1 = obj.nextInt();
        System.out.print("Enter the Value of Y2 :");
        int Y2 = obj.nextInt();
        int d=2;
        double a = Math.sqrt((Math.pow((X2-X1),d)+Math.pow((Y2-Y1),d)));
        
        System.out.println(a);
    }
}