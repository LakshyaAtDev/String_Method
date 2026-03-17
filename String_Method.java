package company;
import java.util.Scanner;
public class String_Method {
    static void main() {
        System.out.println("Enter your Name below (only name) and get a various style of text :");
        Scanner sc=new Scanner(System.in);
        String name=sc.next();
        System.out.print("Capital letters : ");
        System.out.println(name.toUpperCase());
        System.out.print("Small letters : ");
        System.out.println(name.toLowerCase());
        System.out.print("No. of letters in your name : ");
        System.out.println(name.length());
        System.out.println("Enter your name to verify : ");
        String tg=sc.next();
                if (name.equalsIgnoreCase(tg)) {
            System.out.println("Name matched ✅");
        } else {
            System.out.println("Enter your Name Again ❌");
            String cc=sc.next();

        }



    }
}
