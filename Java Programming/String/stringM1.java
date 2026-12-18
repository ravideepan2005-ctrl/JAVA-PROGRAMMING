package String;
import java.util.*;
class stringM1 {
    public static void main (String[]args){
        Scanner obj = new Scanner(System.in);
        String S =  obj.nextLine();
        String rev="";
        for (int i= S.length()-1; i>=0; i--)
        {
            rev=rev+S.charAt(i);
        }
        System.out.println(rev);
    }
}