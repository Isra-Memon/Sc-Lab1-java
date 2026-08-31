import java.util.Scanner;
import javax.sound.sampled.SourceDataLine;
public class Task01{
    public static void main (String[] args){
        Scanner sc = new Scanner (System.in);
        int a,b;
        System.out.print("enter number 1:");
        a =sc.nextInt();
        System.out.print("enter number 2:");
        b =sc.nextInt();
        a=a+b;
        
        b=a-b;
        a=a-b;
        System.out.println("after swap the number are a="+a+ " b=" +b);
        //System.out.println("after swap the numbers are a="+b+"b=
        //"+a);
    System.out.println(".()");
    
       

    }
}