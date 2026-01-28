package Demo;
import java.util.Scanner;
public class task3 {
   static void main () {
       Scanner sc = new Scanner(System.in) ;
       System.out.println("Web:  ");
       String name0 = sc.nextLine();
       System.out.println("Category:  ");
       String name = sc.nextLine();

       System.out.println("Brand:  ");
       String name2 = sc.nextLine();

       System.out.println("Price:  ");
       String price = sc.nextLine();

       System.out.println("Web:" + name0);
       System.out.println("Category:" + name);
       System.out.println("Brand:" + name2);
       System.out.println("Price:" + price);
    }
}
