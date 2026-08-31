import java.util.Scanner;
public class Task02{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter any character:");
        char symbol = sc.next().charAt(0);
        int ascii = (int) symbol; 
        System.out.print(ascii);
    }
}